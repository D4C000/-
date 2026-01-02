import { createRouter, createWebHistory } from 'vue-router'

const routes = [
  {
    path: '/login',
    name: 'Login',
    component: () => import('@/views/auth/Login.vue'),
    meta: { title: '管理员登录' }
  },
  {
    path: '/',
    component: () => import('@/layouts/AdminLayout.vue'),
    redirect: '/dashboard',
    meta: { requiresAuth: true },
    children: [
      {
        path: 'dashboard',
        name: 'Dashboard',
        component: () => import('@/views/Dashboard.vue'),
        meta: { title: '首页' }
      },
      {
        path: 'members',
        name: 'Members',
        component: () => import('@/views/members/MemberList.vue'),
        meta: { title: '会员管理' }
      },
      {
        path: 'members/:id',
        name: 'MemberDetail',
        component: () => import('@/views/members/MemberDetail.vue'),
        meta: { title: '会员详情' }
      },
      {
        path: 'recharge',
        name: 'Recharge',
        component: () => import('@/views/recharge/RechargeList.vue'),
        meta: { title: '充值管理' }
      },
      {
        path: 'consumption',
        name: 'Consumption',
        component: () => import('@/views/consumption/ConsumptionList.vue'),
        meta: { title: '消费管理' }
      },
      {
        path: 'seats',
        name: 'Seats',
        component: () => import('@/views/seats/SeatList.vue'),
        meta: { title: '座位管理' }
      },
      {
        path: 'seats/:id',
        name: 'SeatDetail',
        component: () => import('@/views/seats/SeatDetail.vue'),
        meta: { title: '座位详情' }
      }
    ]
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

// 路由守卫
router.beforeEach((to, from, next) => {
  const token = localStorage.getItem('admin_token')
  
  if (to.meta.requiresAuth && !token) {
    next('/login')
  } else if (to.path === '/login' && token) {
    next('/')
  } else {
    next()
  }
})

export default router

