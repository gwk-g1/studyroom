<template>
  <div class="user-room-container">
    <!-- 自习室标题和日期选择 -->
    <div class="room-header">
      <h2>自习室座位预约</h2>
      <div class="date-control">
        <span class="label">选择预约日期：</span>
        <el-date-picker
          v-model="selectedDate"
          type="date"
          placeholder="选择日期"
          format="YYYY-MM-DD"
          value-format="YYYY-MM-DD"
          :disabled-date="disabledDate"
          @change="handleDateChange"
        />
        <el-button type="primary" @click="handleRefresh">
          刷新数据
        </el-button>
      </div>
    </div>

    <!-- 状态说明 -->
    <div class="status-info">
      <div class="status-item">
        <span class="status-dot available"></span>
        <span>可预约</span>
      </div>
      <div class="status-item">
        <span class="status-dot booked"></span>
        <span>已预约</span>
      </div>
      <div class="status-item">
        <span class="status-dot unavailable"></span>
        <span>不可用</span>
      </div>
      <div class="status-item">
        <span class="status-dot pending"></span>
        <span>申请中</span>
      </div>
      <div class="status-item">
        <span class="status-dot signed"></span>
        <span>已签到</span>
      </div>
    </div>

    <!-- 座位布局 -->
    <div class="seats-container">
      <div class="seats-grid" :style="gridStyle">
        <div
          v-for="seat in seats"
          :key="seat.id"
          :class="['seat', getSeatStatusClass(seat)]"
          :style="getSeatStyle(seat)"
          @click="handleSeatClick(seat)"
        >
  
          <div class="seat-number">{{ seat.id }}<span class="iconfont icon-zhuozi"></span></div>
          <div class="seat-position">{{ seat.position }}</div>
          <div v-if="getSeatStatusText(seat)" class="seat-status">
            {{ getSeatStatusText(seat) }}
            <img v-if="seat.status"  :src="showStudyLogo(seat)" alt="">
            <!-- <img v-else-if="seat.status==0||seat.status==2||seat.status==3"  src="@/assets/svg/hashiqi.svg" alt=""> -->
          </div>
        </div>
      </div>
    </div>

    <!-- 座位详情弹窗 -->
    <el-dialog
      v-model="dialogVisible"
      :title="`座位 ${selectedSeat?.position} 详情`"
      width="600px"
    >
      <div v-if="selectedSeat" class="seat-detail">
        <div class="detail-info">
          <p><strong>座位号：</strong> {{ selectedSeat.id }}</p>
          <p><strong>位置：</strong> {{ selectedSeat.position }}</p>
          <p><strong>当前状态：</strong> {{ getSeatStatusText(selectedSeat) }}</p>
          <p><strong>选择日期：</strong> {{ selectedDate }}</p>
        </div>

        <div class="reservation-history">
          <h4>预约记录（{{ selectedDate }}）</h4>
          <el-table
            v-if="selectedSeatReservations.length > 0"
            :data="selectedSeatReservations"
            style="width: 100%"
            max-height="200"
          >
            <el-table-column prop="username" label="姓名" width="80" />
            <el-table-column prop="className" label="班级" width="100" />
            <el-table-column prop="reserveDate" label="预约日期" width="110" />
            <el-table-column label="状态" width="80">
              <template #default="{ row }">
                <el-tag :type="getReservationStatusTag(row.status)" size="small">
                  {{ getReservationStatusText(row.status) }}
                </el-tag>
              </template>
            </el-table-column>
          </el-table>
          <p v-else class="no-data">该日期暂无预约记录</p>
        </div>

        <div class="dialog-footer">
          <el-button
            type="primary"
            :disabled="!canReserve"
            @click="handleReservation"
          >
            {{ reserveButtonText }}
          </el-button>
          <el-button @click="dialogVisible = false">关闭</el-button>
        </div>
      </div>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import request from '@/utils/request'
import { useAuthStore } from '@/store/auth'
import { useRoute } from 'vue-router'
const route=useRoute()
let userStore=useAuthStore()
// 响应式数据
const seats = ref([])
const selectedDate = ref('')
const selectedSeat = ref(null)
const dialogVisible = ref(false)
const roomId = ref(1) // 可以根据实际情况从路由或props获取

// 初始化当前日期
const initDate = () => {
  const today = new Date()
  const year = today.getFullYear()
  const month = String(today.getMonth() + 1).padStart(2, '0')
  const day = String(today.getDate()).padStart(2, '0')
  selectedDate.value = `${year}-${month}-${day}`
}

// 获取座位数据
const fetchSeats = async () => {
  try {
    // 这里应该替换为实际的API地址
    const result = await request.get(`/seat/seathelp/${roomId.value}`)
    console.log(result);
    if (result.code === 1) {
      seats.value = result.data
      ElMessage.success('座位数据加载成功')
    } else {
      ElMessage.error(result.msg || '加载失败')
    }
  } catch (error) {
    console.error('获取座位数据失败:', error)
    ElMessage.error('网络错误，请稍后重试')

  }
}

// 获取座位状态类
const getSeatStatusClass = (seat) => {
  // 座位未开放
  if (seat.status !== 1) {
    return 'unavailable'
  }
  
  // 获取选定日期的预约状态
  const reservations = getSeatReservationsForDate(seat, selectedDate.value)
  
  // 检查是否有成功的预约
  const hasSuccessfulReservation = reservations.some(r => r.status === 1)
  if (hasSuccessfulReservation) {
    return 'booked'
  }
  
  // 检查是否有申请中的预约
  const hasPendingReservation = reservations.some(r => r.status === 0)
  if (hasPendingReservation) {
    return 'pending'
  }
  
  // 检查是否有已签到的预约
  const hasSignedReservation = reservations.some(r => r.status === 4)
  if (hasSignedReservation) {
    return 'signed'
  }
  
  // 默认可用
  return 'available'
}

// 获取座位状态文本
const getSeatStatusText = (seat) => {
  const statusClass = getSeatStatusClass(seat)
  const statusMap = {
    'available': '可预约',
    'booked': '已预约',
    'unavailable': '不可用',
    'pending': '申请中',
    'signed': '已签到'
  }
  return statusMap[statusClass]
}

// 获取座位的预约信息（指定日期）
const getSeatReservationsForDate = (seat, date) => {
  if (!seat.reservationList || !date) return []
  return seat.reservationList.filter(reservation => reservation.reserveDate === date)
}

// 获取座位样式（使用position属性）
const getSeatStyle = (seat) => {
  try {
    const [row, col] = seat.position.split(',').map(Number)
    return {
      gridRow: row,
      gridColumn: col
    }
  } catch (e) {
    console.error('座位位置格式错误:', seat.position)
    return {}
  }
}

// 计算网格布局样式
const gridStyle = computed(() => {
  if (seats.value.length === 0) return {}
  
  // 找出最大行和列
  let maxRow = 0
  let maxCol = 0
  
  seats.value.forEach(seat => {
    try {
      const [row, col] = seat.position.split(',').map(Number)
      maxRow = Math.max(maxRow, row)
      maxCol = Math.max(maxCol, col)
    } catch (e) {
      // 忽略格式错误的position
    }
  })
  
  return {
    gridTemplateRows: `repeat(${maxRow}, 1fr)`,
    gridTemplateColumns: `repeat(${maxCol}, 1fr)`
  }
})

// 处理座位点击
const handleSeatClick = (seat) => {
  // 如果座位不可用，不显示详情
  if (seat.status !== 1) {
    ElMessage.warning('该座位当前不可用')
    return
  }
  
  selectedSeat.value = seat
  dialogVisible.value = true
}

// 计算选中座位的预约信息
const selectedSeatReservations = computed(() => {
  if (!selectedSeat.value || !selectedDate.value) return []
  return getSeatReservationsForDate(selectedSeat.value, selectedDate.value)
})

// 判断是否可以预约
const canReserve = computed(() => {
  if (!selectedSeat.value || !selectedDate.value) return false
  
  // 座位必须开放
  if (selectedSeat.value.status !== 1) return false
  
  
  // 检查该日期是否已有成功预约
  const reservations = selectedSeatReservations.value
  const hasSuccessfulReservation = reservations.some(r => r.status === 1||r.status===4)
  
  // 不能预约过去的时间
  const selected = new Date(selectedDate.value)
  const today = new Date()
  today.setHours(0, 0, 0, 0)
  
  return !hasSuccessfulReservation && selected >= today
})

// 预约按钮文本
const reserveButtonText = computed(() => {
  if (!canReserve.value) {
    return '不可预约'
  }
  
  // 检查是否有申请中的记录
  const hasPending = selectedSeatReservations.value.some(r => r.status === 0)
  return hasPending ? '已有申请中' : '立即预约'
})

// 处理预约ss
const handleReservation = async () => {
  if (!canReserve.value) {
    ElMessage.warning('当前不可预约该座位')
    return
  }
  
  try {
    ElMessageBox.confirm(
      `确认预约座位 ${selectedSeat.value.position}，日期：${selectedDate.value}？`,
      '确认预约',
      {
        confirmButtonText: '确认',
        cancelButtonText: '取消',
        type: 'warning',
      }
    ).then(async () => {
      // 这里调用预约API
      const response = await request.post('/record',{
        userId:userStore.user.id,
        username:userStore.user.username,
        className:userStore.user.className,
        seatId: selectedSeat.value.id,
        roomId: selectedSeat.value.roomId,
        reserveDate: selectedDate.value,
        status:0
      })
      if (response.code === 1) {
        ElMessage.success('预约申请已提交，请等待审核')
        dialogVisible.value = false
        // 刷新座位数据
        await fetchSeats()
      } else {
        ElMessage.error(response.msg || '预约失败')
      }
    })
  } catch (error) {
    console.error('预约失败:', error)
  }
}

// 处理日期变化
const handleDateChange = () => {
  // 日期变化时刷新视图
  // 这里可以重新获取数据或只是更新本地状态
}

// 处理刷新
const handleRefresh = () => {
  fetchSeats()
  ElMessage.info('正在刷新数据...')
}

// 禁用过去的日期和7天后的日期
const disabledDate = (time) => {
  const today = new Date()
  today.setHours(0, 0, 0, 0)
  const futureDate=new Date()
  futureDate.setDate(today.getDate()+7)
  futureDate.setHours(0, 0, 0, 0)
  return time.getTime() < today.getTime()||time.getTime()>futureDate.getTime()
}

// 获取预约状态标签类型
const getReservationStatusTag = (status) => {
  const tagMap = {
    0: 'warning',  // 申请中
    1: 'success',  // 申请成功
    2: 'danger',   // 申请失败
    3: 'info',     // 已取消
    4: ''          // 已签到
  }
  return tagMap[status] || ''
}

// 获取预约状态文本
const getReservationStatusText = (status) => {
  const textMap = {
    0: '申请中',
    1: '成功',
    2: '失败',
    3: '已取消',
    4: '已签到'
  }
  return textMap[status] || '未知'
}

//根据seat里面的list遍历打印动物图标
function showStudyLogo(seat){
  if(seat.reservationList.find(x=>x.reserveDate==selectedDate.value &&(x.status==1||x.status==4))) return new URL(`@/assets/svg/hashiqi.svg`,import.meta.url).href
  return new URL(`@/assets/svg/cangsu.svg`,import.meta.url).href
}
// 生命周期钩子
onMounted(() => {
  roomId.value=route.query.id
  initDate()
  fetchSeats()
})
</script>

<style scoped>
  @import url('@/assets/iconfont/iconfont.css');
  .iconfont{
    font-size: 40px;
    color: #409eff;
  }
.user-room-container {
  padding: 20px;
  max-width: 1200px;
  margin: 0 auto;
}

.room-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 24px;
  padding-bottom: 16px;
  border-bottom: 1px solid #e4e7ed;
}

.room-header h2 {
  margin: 0;
  color: #303133;
}

.date-control {
  display: flex;
  align-items: center;
  gap: 12px;
}

.date-control .label {
  font-size: 14px;
  color: #606266;
}

.status-info {
  display: flex;
  justify-content: center;
  gap: 24px;
  margin-bottom: 24px;
  padding: 16px;
  background-color: #f5f7fa;
  border-radius: 8px;
}

.status-item {
  display: flex;
  align-items: center;
  gap: 8px;
}

.status-dot {
  width: 12px;
  height: 12px;
  border-radius: 50%;
}

.status-dot.available {
  background-color: #67c23a;
}

.status-dot.booked {
  background-color: #409eff;
}

.status-dot.unavailable {
  background-color: #909399;
}

.status-dot.pending {
  background-color: #e6a23c;
}

.status-dot.signed {
  background-color: #f56c6c;
}

.seats-container {
  background-color: #f9f9f9;
  border-radius: 8px;
  padding: 24px;
  min-height: 500px;
}

.seats-grid {
  display: grid;
  gap: 16px;
  grid-auto-rows: minmax(100px, auto);
}

.seat {
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  border-radius: 8px;
  cursor: pointer;
  transition: all 0.3s ease;
  border: 2px solid transparent;
  padding: 12px;
  user-select: none;
}

.seat:hover {
  transform: translateY(-2px);
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
}

.seat.available {
  background-color: #f0f9eb;
  border-color: #c2e7b0;
  color: #67c23a;
}

.seat.booked {
  background-color: #ecf5ff;
  border-color: #b3d8ff;
  color: #409eff;
}

.seat.unavailable {
  background-color: #f4f4f5;
  border-color: #d3d4d6;
  color: #909399;
  cursor: not-allowed;
}

.seat.pending {
  background-color: #fdf6ec;
  border-color: #f5dab1;
  color: #e6a23c;
}

.seat.signed {
  background-color: #fef0f0;
  border-color: #fbc4c4;
  color: #f56c6c;
}

.seat-number {
  font-size: 18px;
  font-weight: bold;
  margin-bottom: 4px;
}

.seat-position {
  font-size: 12px;
  opacity: 0.8;
  margin-bottom: 4px;
}

.seat-status {
  font-size: 12px;
  font-weight: 500;
  img{
    width: 50px;
    height: 50px;
  }
}

.seat-detail {
  padding: 8px 0;
}

.detail-info p {
  margin: 8px 0;
  font-size: 14px;
}

.reservation-history {
  margin-top: 20px;
}

.reservation-history h4 {
  margin-bottom: 12px;
  color: #303133;
}

.no-data {
  text-align: center;
  color: #909399;
  padding: 20px;
}

.dialog-footer {
  display: flex;
  justify-content: flex-end;
  gap: 12px;
  margin-top: 20px;
  padding-top: 20px;
  border-top: 1px solid #e4e7ed;
}

/* 响应式设计 */
@media (max-width: 768px) {
  .room-header {
    flex-direction: column;
    align-items: flex-start;
    gap: 16px;
  }
  
  .date-control {
    width: 100%;
    flex-wrap: wrap;
  }
  
  .status-info {
    flex-wrap: wrap;
    gap: 12px;
  }
  
  .seats-container {
    padding: 16px;
  }
  
  .seat {
    padding: 8px;
  }
  
  .seat-number {
    font-size: 16px;
  }
}
</style>