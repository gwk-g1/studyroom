<template>
  <div class="dashboard-container">
    <!-- 顶部统计卡片 -->
    <el-row :gutter="20" class="stats-row">
      <el-col :xs="24" :sm="12" :md="6" :lg="6" :xl="6">
        <el-card shadow="hover" class="stats-card">
          <div class="card-content">
            <div class="card-icon" style="background-color: #409eff;">
              <i class="el-icon-user"></i>
            </div>
            <div class="card-info">
              <div class="card-title">今日申请人数</div>
              <div class="card-value">{{ stats.todayApplications }}</div>
            </div>
          </div>
        </el-card>
      </el-col>
      
      <el-col :xs="24" :sm="12" :md="6" :lg="6" :xl="6">
        <el-card shadow="hover" class="stats-card">
          <div class="card-content">
            <div class="card-icon" style="background-color: #67c23a;">
              <i class="el-icon-success"></i>
            </div>
            <div class="card-info">
              <div class="card-title">今日预约成功</div>
              <div class="card-value">{{ stats.todaySuccessful }}</div>
            </div>
          </div>
        </el-card>
      </el-col>
      
      <el-col :xs="24" :sm="12" :md="6" :lg="6" :xl="6">
        <el-card shadow="hover" class="stats-card">
          <div class="card-content">
            <div class="card-icon" style="background-color: #e6a23c;">
              <i class="el-icon-check"></i>
            </div>
            <div class="card-info">
              <div class="card-title">今日签到人数</div>
              <div class="card-value">{{ stats.todayCheckins }}</div>
            </div>
          </div>
        </el-card>
      </el-col>
      
      <el-col :xs="24" :sm="12" :md="6" :lg="6" :xl="6">
        <el-card shadow="hover" class="stats-card">
          <div class="card-content">
            <div class="card-icon" style="background-color: #909399;">
              <i class="el-icon-data-analysis"></i>
            </div>
            <div class="card-info">
              <div class="card-title">总预约记录</div>
              <div class="card-value">{{ stats.totalRecords }}</div>
            </div>
          </div>
        </el-card>
      </el-col>
    </el-row>

    <!-- 图表和数据表格 -->
    <el-row :gutter="20" class="chart-row">
      <!-- 预约状态分布 -->
      <el-col :xs="24" :sm="24" :md="12" :lg="12" :xl="12">
        <el-card shadow="hover" class="chart-card">
          <template #header>
            <div class="chart-header">
              <span>预约状态分布</span>
            </div>
          </template>
          <div id="statusChart" style="width: 100%; height: 300px;"></div>
        </el-card>
      </el-col>

      <!-- 教室预约热度 -->
      <el-col :xs="24" :sm="24" :md="12" :lg="12" :xl="12">
        <el-card shadow="hover" class="chart-card">
          <template #header>
            <div class="chart-header">
              <span>教室预约热度</span>
            </div>
          </template>
          <div id="roomChart" style="width: 100%; height: 300px;"></div>
        </el-card>
      </el-col>
    </el-row>

    <!-- 预约记录表格 -->
    <el-card shadow="hover" class="table-card">
      <template #header>
        <div class="table-header">
          <span>最新预约记录</span>
          <div>
            <el-date-picker
              v-model="filterDate"
              type="date"
              placeholder="选择日期筛选"
              format="YYYY-MM-DD"
              value-format="YYYY-MM-DD"
              @change="filterByDate"
              style="margin-right: 10px;"
            />
            <el-select v-model="filterStatus" placeholder="按状态筛选" @change="filterByStatus" clearable>
              <el-option label="申请中" value="0"></el-option>
              <el-option label="申请成功" value="1"></el-option>
              <el-option label="申请失败" value="2"></el-option>
              <el-option label="已取消" value="3"></el-option>
              <el-option label="已签到" value="4"></el-option>
            </el-select>
          </div>
        </div>
      </template>
      
      <el-table
        :data="filteredReservations"
        style="width: 100%"
        stripe
        border
        v-loading="loading"
      >
        <el-table-column prop="id" label="ID" width="80" sortable />
        <el-table-column prop="username" label="用户" width="120" />
        <el-table-column prop="className" label="班级" width="150" />
        <el-table-column prop="roomId" label="教室" width="100">
          <template #default="scope">
            教室{{ scope.row.roomId }}
          </template>
        </el-table-column>
        <el-table-column prop="seatId" label="座位" width="100">
          <template #default="scope">
            座位{{ scope.row.seatId }}
          </template>
        </el-table-column>
        <el-table-column prop="reserveDate" label="预约日期" width="130" sortable />
        <el-table-column prop="time" label="申请时间" width="180" sortable />
        <el-table-column prop="status" label="状态" width="120">
          <template #default="scope">
            <el-tag
              :type="getStatusTagType(scope.row.status)"
              size="small"
            >
              {{ getStatusText(scope.row.status) }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="operatorId" label="操作员" width="100">
          <template #default="scope">
            {{ scope.row.operatorId ? '管理员' + scope.row.operatorId : '-' }}
          </template>
        </el-table-column>
      </el-table>
      
      <!-- 分页 -->
      <div class="pagination-container">
        <el-pagination
          v-model:current-page="currentPage"
          v-model:page-size="pageSize"
          :page-sizes="[10, 20, 30, 50]"
          layout="total, sizes, prev, pager, next, jumper"
          :total="totalRecords"
          @size-change="handleSizeChange"
          @current-change="handleCurrentChange"
        />
      </div>
    </el-card>
  </div>
</template>

<script setup>
import { ref, onMounted, computed } from 'vue'
import * as echarts from 'echarts'
import axios from 'axios'
import request from '@/utils/request'

// 响应数据
const reservations = ref([])
const loading = ref(true)

// 筛选条件
const filterDate = ref('')
const filterStatus = ref('')
const currentPage = ref(1)
const pageSize = ref(10)

// 统计数据
const stats = ref({
  todayApplications: 0,
  todaySuccessful: 0,
  todayCheckins: 0,
  totalRecords: 0
})

// 获取今天的日期字符串
const getTodayDate = () => {
  const today = new Date()
  return today.toISOString().split('T')[0]
}

// 状态文本和标签类型
const getStatusText = (status) => {
  const statusMap = {
    0: '申请中',
    1: '申请成功',
    2: '申请失败',
    3: '已取消',
    4: '已签到'
  }
  return statusMap[status] || '未知'
}

const getStatusTagType = (status) => {
  const typeMap = {
    0: 'warning',
    1: 'success',
    2: 'danger',
    3: 'info',
    4: ''
  }
  return typeMap[status] || 'info'
}

// 计算筛选后的数据
const filteredReservations = computed(() => {
  let filtered = [...reservations.value]
  
  // 按日期筛选
  if (filterDate.value) {
    filtered = filtered.filter(item => item.reserveDate === filterDate.value)
  }
  
  // 按状态筛选
  if (filterStatus.value !== '') {
    filtered = filtered.filter(item => item.status.toString() === filterStatus.value)
  }
  
  // 分页
  const start = (currentPage.value - 1) * pageSize.value
  const end = start + pageSize.value
  return filtered.slice(start, end)
})

// 计算总记录数
const totalRecords = computed(() => {
  let filtered = [...reservations.value]
  
  if (filterDate.value) {
    filtered = filtered.filter(item => item.reserveDate === filterDate.value)
  }
  
  if (filterStatus.value !== '') {
    filtered = filtered.filter(item => item.status.toString() === filterStatus.value)
  }
  
  return filtered.length
})

// 处理分页变化
const handleSizeChange = (val) => {
  pageSize.value = val
  currentPage.value = 1
}

const handleCurrentChange = (val) => {
  currentPage.value = val
}

// 筛选函数
const filterByDate = () => {
  currentPage.value = 1
}

const filterByStatus = () => {
  currentPage.value = 1
}

// 获取数据
const fetchData = async () => {
  try {
    loading.value = true
    const response = await request.get('/dashboard')
    
    if (response.code === 1) {
      reservations.value = response.data
      calculateStats()
      initCharts()
    } else {
      console.error('获取数据失败:', response.msg)
    }
  } catch (error) {
    console.error('请求失败:', error)
  } finally {
    loading.value = false
  }
}

// 计算统计数据
const calculateStats = () => {
  const today = getTodayDate()
  
  stats.value.totalRecords = reservations.value.length
  
  // 今日发起申请人数
  stats.value.todayApplications = reservations.value.filter(item => {
    const itemDate = new Date(item.time).toISOString().split('T')[0]
    return itemDate === today
  }).length
  
  // 预约今日成功人数
  stats.value.todaySuccessful = reservations.value.filter(item => {
    return item.reserveDate === today && (item.status === 1 || item.status === 4)
  }).length
  
  // 今日签到人数
  stats.value.todayCheckins = reservations.value.filter(item => {
    const itemDate = new Date(item.time).toISOString().split('T')[0]
    return itemDate === today && item.status === 4
  }).length
}

// 初始化图表
const initCharts = () => {
  // 预约状态分布饼图
  const statusChart = echarts.init(document.getElementById('statusChart'))
  
  const statusData = {
    0: { name: '申请中', count: 0 },
    1: { name: '申请成功', count: 0 },
    2: { name: '申请失败', count: 0 },
    3: { name: '已取消', count: 0 },
    4: { name: '已签到', count: 0 }
  }
  
  reservations.value.forEach(item => {
    statusData[item.status].count++
  })
  
  const statusChartOption = {
    tooltip: {
      trigger: 'item',
      formatter: '{a} <br/>{b}: {c} ({d}%)'
    },
    legend: {
      orient: 'vertical',
      left: 'left',
      top: 'center'
    },
    series: [
      {
        name: '预约状态',
        type: 'pie',
        radius: ['40%', '70%'],
        avoidLabelOverlap: false,
        itemStyle: {
          borderRadius: 10,
          borderColor: '#fff',
          borderWidth: 2
        },
        label: {
          show: false,
          position: 'center'
        },
        emphasis: {
          label: {
            show: true,
            fontSize: '20',
            fontWeight: 'bold'
          }
        },
        labelLine: {
          show: false
        },
        data: Object.values(statusData).map(item => ({
          value: item.count,
          name: item.name
        }))
      }
    ],
    color: ['#e6a23c', '#67c23a', '#f56c6c', '#909399', '#409eff']
  }
  
  statusChart.setOption(statusChartOption)
  
  // 教室预约热度柱状图
  const roomChart = echarts.init(document.getElementById('roomChart'))
  
  const roomData = {}
  reservations.value.forEach(item => {
    const roomKey = `教室${item.roomId}`
    roomData[roomKey] = (roomData[roomKey] || 0) + 1
  })
  
  const roomChartOption = {
    tooltip: {
      trigger: 'axis',
      axisPointer: {
        type: 'shadow'
      }
    },
    grid: {
      left: '3%',
      right: '4%',
      bottom: '3%',
      containLabel: true
    },
    xAxis: {
      type: 'category',
      data: Object.keys(roomData),
      axisLabel: {
        interval: 0,
        rotate: 0
      }
    },
    yAxis: {
      type: 'value',
      name: '预约次数'
    },
    series: [
      {
        name: '预约次数',
        type: 'bar',
        data: Object.values(roomData),
        itemStyle: {
          color: new echarts.graphic.LinearGradient(0, 0, 0, 1, [
            { offset: 0, color: '#83bff6' },
            { offset: 0.5, color: '#188df0' },
            { offset: 1, color: '#188df0' }
          ])
        },
        emphasis: {
          itemStyle: {
            color: new echarts.graphic.LinearGradient(0, 0, 0, 1, [
              { offset: 0, color: '#2378f7' },
              { offset: 0.7, color: '#2378f7' },
              { offset: 1, color: '#83bff6' }
            ])
          }
        }
      }
    ]
  }
  
  roomChart.setOption(roomChartOption)
  
  // 窗口大小变化时重绘图表
  window.addEventListener('resize', () => {
    statusChart.resize()
    roomChart.resize()
  })
}

// 页面加载时获取数据
onMounted(() => {
  fetchData()
})
</script>

<style scoped>
.dashboard-container {
  padding: 20px;
  background-color: #f5f7fa;
  min-height: 100vh;
}

.stats-row {
  margin-bottom: 20px;
}

.stats-card {
  height: 100%;
}

.card-content {
  display: flex;
  align-items: center;
}

.card-icon {
  width: 60px;
  height: 60px;
  border-radius: 8px;
  display: flex;
  align-items: center;
  justify-content: center;
  margin-right: 15px;
}

.card-icon i {
  font-size: 28px;
  color: white;
}

.card-info {
  flex: 1;
}

.card-title {
  font-size: 14px;
  color: #909399;
  margin-bottom: 8px;
}

.card-value {
  font-size: 28px;
  font-weight: bold;
  color: #303133;
}

.chart-row {
  margin-bottom: 20px;
}

.chart-card {
  height: 400px;
}

.chart-header {
  font-weight: bold;
  font-size: 16px;
}

.table-card {
  margin-top: 20px;
}

.table-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.pagination-container {
  margin-top: 20px;
  display: flex;
  justify-content: flex-end;
}

/* 响应式调整 */
@media (max-width: 768px) {
  .stats-row .el-col {
    margin-bottom: 15px;
  }
  
  .table-header {
    flex-direction: column;
    align-items: flex-start;
  }
  
  .table-header > div {
    margin-top: 10px;
    width: 100%;
  }
  
  .chart-card {
    height: 350px;
    margin-bottom: 15px;
  }
}
</style>