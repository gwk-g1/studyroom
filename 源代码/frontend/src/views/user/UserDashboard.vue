<template>
  <h3>我的预约总数目：{{pageData.length||0 }}</h3>
  <h3>我的预约成功的次数：{{successReserveCount+successSignCount}}</h3>
  <h3>我的签到成功的次数：{{successSignCount}}</h3>
</template>

<script lang='ts' setup>
import { ref, reactive, onMounted, computed } from 'vue'
import { ElMessage } from 'element-plus'
import request from '@/utils/request'
import { useAuthStore } from '@/store/auth';
let userStore = useAuthStore()
let pageData=ref([])
let successReserveCount=computed(()=>{
  return pageData.value.filter(r=>r.status==1).length
})
let successSignCount=computed(()=>{
  return pageData.value.filter(r=>r.status==4).length
})
const fetchReservations = async () => {
  try {

    const { code, data, msg } = await request.get(`record/${userStore.user.id}`)
    console.log(data);
    if (code === 1) {
      pageData.value = data
    } else {
      ElMessage.error(msg || '获取数据失败')
    }
  } catch (error) {
    ElMessage.error('请求失败：' + error.message)
  } 
}
onMounted(() => {
  fetchReservations()
})
</script>

<style scoped></style>