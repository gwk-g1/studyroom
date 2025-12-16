import { createRouter, createWebHashHistory } from 'vue-router'
import type { RouteRecordRaw } from 'vue-router'

const routes: RouteRecordRaw[] = [
  {
    path: '/',
    redirect: '/login'
  },

  {
    path: '/login',
    name: 'Login',
    component: () => import('@/views/auth/Login.vue')
  },
  {
    path: '/register',
    name: 'Register',
    component: () => import('@/views/auth/Register.vue')
  },
  //用户路由
  {
    path: '/user',
    name: 'User',
    redirect:'/user/dashboard',
    component: () => import('@/views/user/UserLayout.vue'),
    meta: { requiresAuth: true },
    children: [
      {
        path: 'dashboard',
        name: 'UserDashboard',
        component: () => import('@/views/user/UserDashboard.vue')
      },
      {
        path: 'room',
        name: 'UserRoom',
        component: () => import('@/views/user/UserRoom.vue')
      },
      {
        path: 'seat',
        name: 'UserSeat',
        component: () => import('@/views/user/UserSeat.vue')
      },
      {
        path: 'record',
        name: 'UserRecord',
        component: () => import('@/views/user/UserRecord.vue')
      },
      {
        path: 'account',
        name: 'UserAccount',
        component: () => import('@/views/user/UserAccount.vue')
      }
    ]
  },

  // 管理员路由
  {
    path: '/admin',
    name: 'Admin',
    redirect: '/admin/dashboard',
    component: () => import('@/views/admin/AdminLayout.vue'),
    meta: { requiresAuth: true, requiresAdmin: true },
    beforeEnter:(to,from,next)=>{
                  console.log('独享路由守卫',to,from);
                  if(to.meta.requiresAdmin){
                      if(JSON.parse(localStorage.getItem('user')).role==='administrator'){
                          next()//保安放行
                      }else{
                          alert('无权限查看')
                          router.back()
                      }
                  }else{
                      next()//保安放行
                  }
              },
    children: [
      {
        path: 'dashboard',
        name: 'AdminDashboard',
        component: () => import('@/views/admin/Dashboard.vue')
      },
      {
        path: 'rooms',
        name: 'AdminStudyRooms',
        component: () => import('@/views/admin/RoomManagement.vue')
      },
      {
        path: 'users',
        name: 'AdminUsers',
        component: () => import('@/views/admin/UserManagement.vue')
      },
      {
        path: 'reservations',
        name: 'AdminReservations',
        component: () => import('@/views/admin/RecordManagement.vue')
      },
      {
        path: 'seats',
        name: 'AdminSeats',
        component: () => import('@/views/admin/SeatsManagement.vue')
      }
    ]
  },

  
  // 通配符路由：匹配所有未定义的路由（必须放在最后！）
  {
    path: '/:pathMatch(.*)*', // Vue Router 4+ 推荐写法，支持嵌套路由匹配
    name: 'NotFound',
    component: () => import('@/views/error/NotFound.vue')
  }
]

const router = createRouter({
  history: createWebHashHistory(),
  routes
})

// 全局路由守卫
// router.beforeEach((to, from, next) => {
//   const token = localStorage.getItem('token')
//   // const userRole = localStorage.getItem('userRole')

//   // if (to.meta.requiresAuth && !token) {
//   if ( && !token) {
//     next('/login')
//   } else if (to.meta.requiresAdmin && userRole !== 'ADMIN') {
//     next('/home')
//   } else {
//     next()
//   }
// })
// router.beforeEach((to,from,next)=>{
//   if(localStorage.getItem('token')) next()
//   alert('未登录，请先登录')
//   router.push('/login')
// })

export default router