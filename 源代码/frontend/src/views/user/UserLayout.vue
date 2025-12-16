<template>
  <el-container class="user-container">
    <!-- 侧边栏 -->
    <el-aside width="200px" class="sidebar">
      <div class="logo">
        <h2>用户自习室</h2>
      </div>
      <el-menu
        :default-active="activeMenu"
        class="admin-menu"
        router
        @select="handleMenuSelect"
      >
        <el-menu-item index="/user/dashboard">
          <el-icon><Histogram /></el-icon>
          <span>数据大屏</span>
        </el-menu-item>
        <el-menu-item index="/user/room">
          <el-icon><OfficeBuilding /></el-icon>
          <span>自习室</span>
        </el-menu-item>
        <el-menu-item index="/user/record">
          <el-icon><Notebook /></el-icon>
          <span>预约记录</span>
        </el-menu-item>
          <el-menu-item index="/user/account">
          <el-icon><User /></el-icon>
          <span>我的</span>
        </el-menu-item>
      </el-menu>
    </el-aside>

    <!-- 主内容区 -->
    <el-container>
      <!-- 顶部导航栏 -->
      <el-header class="header">
        <div class="header-left">
          <h1>Banner</h1>
        </div>
        <div class="header-right">
          <el-dropdown>
            <span class="user-info">
              <el-avatar size="small" src="https://cube.elemecdn.com/3/7c/3ea6beec64369c2642b92c6726f1epng.png" />
              <span style="margin-left: 8px;">学生</span>
              <el-icon class="el-icon--right"><arrow-down /></el-icon>
            </span>
            <template #dropdown>
              <el-dropdown-menu>
                <el-dropdown-item>个人中心</el-dropdown-item>
                <el-dropdown-item @click="logout">退出登录</el-dropdown-item>
              </el-dropdown-menu>
            </template>
          </el-dropdown>
        </div>
      </el-header>

      <!-- 内容区 -->
      <el-main class="main-content">
        <!-- <div class="page-title">
          <h2>{{ pageTitle }}</h2>
        </div> -->
        <div class="content-wrapper">
          <RouterView />
        </div>
      </el-main>
    </el-container>
  </el-container>
</template>

<script lang="ts" setup>
import { ref, computed, watch } from 'vue'
import { useRouter, useRoute } from 'vue-router'
import {
  Histogram,
  OfficeBuilding,
  User,
  Notebook,
  ArrowDown
} from '@element-plus/icons-vue'

const router = useRouter()
const route = useRoute()

// 当前激活菜单
const activeMenu = ref<string>('')

// 根据路由更新激活菜单
watch(
  () => route.path,
  (newPath) => {
    activeMenu.value = newPath
  },
  { immediate: true }
)
//退出登录
function logout(){
  localStorage.removeItem('token')
  localStorage.removeItem('user')
  router.push('/login')
}
// 页面标题映射
// const pageTitleMap: Record<string, string> = {
//   '/admin/dashboard': '数据大屏',
//   '/admin/rooms': '自习室管理',
//   '/admin/users': '用户管理',
//   '/admin/reservations': '预约记录'
// }

// // 当前页面标题
// const pageTitle = computed(() => {
//   return pageTitleMap[route.path] || '后台管理'
// })

// 菜单选择事件
const handleMenuSelect = (index: string) => {
  router.push(index)
}
</script>

<style scoped>
.user-container {
  height: 100vh;
  overflow: hidden;
}

.sidebar {
  background-color: #304156;
  color: #fff;
  transition: width 0.3s;
}

.logo {
  height: 60px;
  display: flex;
  align-items: center;
  justify-content: center;
  border-bottom: 1px solid #2c3e50;
}

.logo h2 {
  color: #fff;
  font-size: 18px;
  margin: 0;
}

.admin-menu {
  border-right: none;
  background-color: #304156;
  color: #bfcbd9;
}

.admin-menu :deep(.el-menu-item) {
  color: #bfcbd9;
}

.admin-menu :deep(.el-menu-item.is-active) {
  background-color: #263445;
  color: #409eff;
}

.admin-menu :deep(.el-menu-item:hover) {
  background-color: #263445;
}

.header {
  display: flex;
  align-items: center;
  justify-content: space-between;
  background-color: #fff;
  border-bottom: 1px solid #e6e6e6;
  padding: 0 20px;
}

.header-left h1 {
  margin: 0;
  font-size: 20px;
  color: #333;
}

.user-info {
  display: flex;
  align-items: center;
  cursor: pointer;
}

.main-content {
  background-color: #f5f7fa;
  padding: 20px;
  overflow-y: auto;
}

.page-title {
  margin-bottom: 20px;
}

.page-title h2 {
  margin: 0;
  font-size: 24px;
  color: #333;
}

.content-wrapper {
  background-color: #fff;
  border-radius: 4px;
  padding: 20px;
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1);
}
</style>