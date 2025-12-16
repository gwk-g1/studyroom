<!-- src/views/NotFound.vue -->
<template>
  <div v-if="isLogined" class="not-found-container">
    <h1>404 - 页面不存在</h1>
    <p>你访问的地址不存在，请检查网址是否正确</p>
    <button @click="goBack" class="back-btn">返回上一页</button>
    <button  @click="goHome" class="home-btn">回到首页</button>

  </div>
  <div v-else>未登录，{{ count }}秒后将跳转到登录界面</div>
</template>

<script setup>
import { computed, onMounted, ref } from 'vue';
import { useRouter } from 'vue-router';

const router = useRouter();

// 返回上一页
const goBack = () => {
  router.go(-1);
};
let count=ref(5)
// 跳转到首页
const goHome = () => {
  if(JSON.parse(localStorage.getItem('user')).role==='administrator') router.push('/admin');
  else router.push('/user')
};
let isLogined=computed(()=>{
  return localStorage.getItem('token')!=null
})
onMounted(()=>{
  if(localStorage.getItem('token')==null){//未登录
    let inter= setInterval(() => {
      count.value--
    }, 1000);
    setTimeout(() => {
      clearInterval(inter)
      router.push('/')
    }, 5000);
  }
})
</script>

<style scoped>
.not-found-container {
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  height: 100vh;
  gap: 20px;
  font-size: 18px;
}

h1 {
  font-size: 80px;
  color: #e53e3e;
  margin: 0;
}

.back-btn, .home-btn {
  padding: 10px 20px;
  border: none;
  border-radius: 4px;
  cursor: pointer;
  font-size: 16px;
}

.back-btn {
  background-color: #e2e8f0;
  color: #1a202c;
}

.home-btn {
  background-color: #4299e1;
  color: white;
}
</style>