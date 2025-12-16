<template>
  <div class="reservation-admin">
    <!-- 数据表格 -->
       <el-table
        :data="tableData"
        v-loading="loading"
        border
        stripe
        style="width: 100%"
      >
        <!-- <el-table-column prop="id" label="ID" width="50" align="center" /> -->
        <!-- <el-table-column prop="userId" label="用户ID" width="100" align="center" /> -->
        <el-table-column prop="roomId" label="自习室ID" width="100" align="center" />
        <el-table-column prop="seatId" label="座位ID" width="100" align="center" />
        <el-table-column prop="username" label="用户名" width="80" align="center"/>
        <el-table-column prop="className" label="班级" width="100" align="center"/>
        <el-table-column prop="reserveDate" label="预约日期" width="120" align="center" />
        <el-table-column prop="status" label="状态" width="100" align="center">
          <template #default="{ row }">
            <el-tag
              :type="getStatusType(row.status)"
              size="small"
            >
              {{ getStatusText(row.status) }}
            </el-tag>
          </template>
        </el-table-column>
          <el-table-column prop="operatorId" label="操作人ID" width="100" align="center">
          <template #default="{ row }">
            {{ row.operatorId || '--' }}
          </template>
        </el-table-column>
        <el-table-column prop="time" label="申请时间" width="180" />
        <el-table-column label="操作" width="200" fixed="right" align="center">
          <template #default="{ row }">
            <div class="action-buttons">
              <el-button
                v-if="row.status === 1"
                type="success"
                size="small"
                @click="handleApprove(row)"
                :loading="approvingId === row.id"
              >
                签到
              </el-button>
              <el-button
                v-if="row.status === 0||row.status === 1"
                type="danger"
                size="small"
                @click="handleReject(row)"
                :loading="rejectingId === row.id"
              >
                取消
              </el-button>
              <span v-else class="no-action">已处理</span>
            </div>
          </template>
        </el-table-column>
      </el-table>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import request from '@/utils/request'
import { useAuthStore } from '@/store/auth'
let userStore=useAuthStore()
// 响应数据
const tableData = ref([])
const loading = ref(false)
const approvingId = ref(null)
const rejectingId = ref(null)
// 获取预约记录列表
const fetchReservations = async () => {
  loading.value = true
  try {
    
    console.log(userStore.user.id);
    const { code, data, msg } = await request.get(`record/${userStore.user.id}`)
    console.log(data);
    if (code === 1) {
      tableData.value = data
    } else {
      ElMessage.error(msg || '获取数据失败')
    }
  } catch (error) {
    ElMessage.error('请求失败：' + error.message)
  } finally {
    loading.value = false
  }
}

// 处理签到
const handleApprove = (row) => {
  ElMessageBox.confirm(
    `签到接口？`,
    '确认操作',
    {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    }
  ).then(async () => {
    approvingId.value = row.id
    try {
      let record={
        id:row.id,
        status:4,
      }
      request.put('/record',record)
      // 更新状态
      row.status = 4
      row.operatorId = userStore.user.id // 管理员ID
      ElMessage.success('已同意该预约申请')
    } catch (error) {
      ElMessage.error('操作失败：' + error.message)
    } finally {
      approvingId.value = null
    }
  }).catch(() => {
    // 用户取消操作
  })
}

// 取消申请
const handleReject = (row) => {
  ElMessageBox.confirm(
    `确定要同意取消该预约申请吗？`,
    '确认操作',
    {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    }
  ).then(async () => {
    rejectingId.value = row.id
    try {
         let record={
        id:row.id,
        status:3,
      }
      request.put('/record',record)
      // 更新状态
      row.status = 3
      row.operatorId = userStore.user.id // 管理员ID
      ElMessage.success('已拒绝该预约申请')
    } catch (error) {
      ElMessage.error('操作失败：' + error.message)
    } finally {
      rejectingId.value = null
    }
  }).catch(() => {
    // 用户取消操作
  })
}


// 获取状态文本
const getStatusText = (status) => {
  const statusMap = {
    0: '申请中',
    1: '申请成功',
    2: '申请失败',
    3:'已取消',
    4:'已签到'
  }
  return statusMap[status] || '未知状态'
}

// 获取状态标签类型
const getStatusType = (status) => {
  const typeMap = {
    0: 'warning',
    1: 'success',
    2: 'danger',
    3:'info',
    4:'primary'
  }
  return typeMap[status] || 'info'
}

// 组件挂载时获取数据
onMounted(() => {
  fetchReservations()
})
</script>

<style scoped>

.action-buttons {
  display: flex;
  gap: 8px;
  justify-content: center;
}

.no-action {
  color: #999;
  font-size: 12px;
}

.pagination-container {
  margin-top: 20px;
  display: flex;
  justify-content: flex-end;
}

.el-form-item {
  margin-bottom: 0;
}
</style>