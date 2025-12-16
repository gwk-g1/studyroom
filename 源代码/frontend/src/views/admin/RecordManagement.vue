<template>
  <div class="reservation-admin">
    <!-- 筛选表单 -->
    <el-card class="filter-card">
      <el-form :model="filterForm" :inline="true" label-width="100px">
        <el-form-item label="预约日期">
          <el-date-picker
            v-model="filterForm.reserveDate"
            type="date"
            placeholder="选择日期"
            value-format="YYYY-MM-DD"
            clearable
          />
        </el-form-item>
        
        <el-form-item label="用户ID">
          <el-input
            v-model="filterForm.userId"
            placeholder="请输入用户ID"
            clearable
          />
        </el-form-item>
        
        <el-form-item label="用户名">
          <el-input
            v-model="filterForm.username"
            placeholder="请输入用户名"
            clearable
          />
        </el-form-item>
        
        <el-form-item label="班级名称">
          <el-input
            v-model="filterForm.className"
            placeholder="请输入班级名称"
            clearable
          />
        </el-form-item>
        
        <el-form-item label="状态">
          <el-select
            v-model.number="filterForm.status"
            placeholder="请选择状态"
            clearable
          >
            <el-option label="申请中" :value="0" />
            <el-option label="申请成功" :value="1" />
            <el-option label="申请失败" :value="2" />
            <el-option label="已取消" :value="3" />
            <el-option label="已签到" :value="4" />
          </el-select>
        </el-form-item>
        
        <el-form-item class="searchandreset">
          <el-button type="primary" @click="handleSearch" :loading="loading" class="search">
            <el-icon><Search /></el-icon>
            搜索
          </el-button>
          <el-button @click="handleReset" class="reset">
            <el-icon><Refresh /></el-icon>
            重置
          </el-button>
        </el-form-item>
      </el-form>
    </el-card>

    <!-- 数据表格 -->
    <el-card class="table-card">
      <el-table
        :data="tableData"
        v-loading="loading"
        border
        stripe
        style="width: 100%"
      >
        <!-- <el-table-column prop="id" label="ID" width="50" align="center" /> -->
        <!-- <el-table-column prop="userId" label="用户ID" width="100" align="center" /> -->
        <el-table-column prop="username" label="用户名" width="80" />
        <el-table-column prop="className" label="班级" width="100" />
        <el-table-column prop="roomId" label="自习室ID" width="100" align="center" />
        <el-table-column prop="seatId" label="座位ID" width="100" align="center" />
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
                v-if="row.status === 0"
                type="success"
                size="small"
                @click="handleApprove(row)"
                :loading="approvingId === row.id"
              >
                同意
              </el-button>
              <el-button
                v-if="row.status === 0"
                type="danger"
                size="small"
                @click="handleReject(row)"
                :loading="rejectingId === row.id"
              >
                拒绝
              </el-button>
              <span v-else class="no-action">已处理</span>
            </div>
          </template>
        </el-table-column>
      </el-table>

      <!-- 分页 -->
      <div class="pagination-container">
        <el-pagination
          v-model:current-page="currentPage"
          v-model:page-size="pageSize"
          :page-sizes="[10, 20, 50, 100]"
          :total="total"
          layout="total, sizes, prev, pager, next, jumper"
          @size-change="handleSizeChange"
          @current-change="handleCurrentChange"
        />
      </div>
    </el-card>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { Search, Refresh } from '@element-plus/icons-vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import axios from 'axios'
import request from '@/utils/request'
import { useAuthStore } from '@/store/auth'
let userStore=useAuthStore()
// 响应数据
const tableData = ref([])
const total = ref(0)
const loading = ref(false)
const currentPage = ref(1)
const pageSize = ref(10)
const approvingId = ref(null)
const rejectingId = ref(null)

// 筛选表单
const filterForm = reactive({
  reserveDate: '',
  userId: '',
  username: '',
  className: '',
  status: ''
})


// 获取预约记录列表
const fetchReservations = async () => {
  loading.value = true
  try {
    const params = {
      page: currentPage.value,
      size: pageSize.value,
      ...Object.fromEntries(
        Object.entries(filterForm).filter(([_, value]) => value !== '')
      )
    }
    console.log(params);
    
    // 这里使用模拟数据
   

    const { code, data, msg } = await request.get('record',{params})
    if (code === 1) {
      tableData.value = data.rows
      total.value = data.total
    } else {
      ElMessage.error(msg || '获取数据失败')
    }
  } catch (error) {
    ElMessage.error('请求失败：' + error.message)
  } finally {
    loading.value = false
  }
}

// 处理同意申请
const handleApprove = (row) => {
  ElMessageBox.confirm(
    `确定要同意用户 ${row.username} 的预约申请吗？`,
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
        status:1,
        operatorId:userStore.user.id
      }
      request.put('/record',record)
      // 更新状态
      row.status = 1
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

// 处理拒绝申请
const handleReject = (row) => {
  ElMessageBox.confirm(
    `确定要拒绝用户 ${row.username} 的预约申请吗？`,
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
        status:2,
        operatorId:userStore.user.id
      }
      request.put('/record',record)
      // 更新状态
      row.status = 2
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

// 处理搜索
const handleSearch = () => {
  currentPage.value = 1
  fetchReservations()
}

// 处理重置
const handleReset = () => {
  Object.keys(filterForm).forEach(key => {
    filterForm[key] = ''
  })
  currentPage.value = 1
  fetchReservations()
}

// 处理分页大小变化
const handleSizeChange = (size) => {
  pageSize.value = size
  fetchReservations()
}

// 处理当前页变化
const handleCurrentChange = (page) => {
  currentPage.value = page
  fetchReservations()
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
.reservation-admin {
}
.filter-card {
  margin-bottom: 20px;
  .searchandreset{
    margin-top: 10px;
    margin-left: 20px;
    .search{
      margin-right: 20px;
     }
    .reset{
    }
  }
  
}

.table-card {
  margin-top: 20px;
}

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