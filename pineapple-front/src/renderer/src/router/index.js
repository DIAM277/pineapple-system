import { createRouter, createWebHashHistory } from 'vue-router'

const routes = [
  {
    path: '/',
    name: 'Login',
    component: () => import('../views/Login.vue')
  },
  {
    path: '/main',
    name: 'Main',
    component: () => import('../layout/MainLayout.vue'),
    redirect: '/main/home',
    children: [
      {
        path: 'home',
        name: 'Home',
        component: () => import('../views/Home.vue'),
        meta: {
          title: '首页',
          requiresAuth: true
        }
      },
      {
        path: 'harvest-data',
        name: 'HarvestData',
        component: () => import('../views/HarvestData.vue'),
        meta: {
          title: '采收数据采集',
          requiresAuth: true
        }
      },
      {
        path: 'harvest-config',
        name: 'HarvestConfig',
        component: () => import('../views/HarvestConfig.vue'),
        meta: {
          title: '采收机配置',
          requiresAuth: true
        }
      },
      {
        path: 'harvest-analysis',
        name: 'HarvestAnalysis',
        component: () => import('../views/HarvestAnalysis.vue'),
        meta: {
          title: '采收数据分析',
          requiresAuth: true
        }
      },
      {
        path: 'harvest-effect',
        name: 'HarvestEffect',
        component: () => import('../views/HarvestEffect.vue'),
        meta: {
          title: '采收效果',
          requiresAuth: true
        }
      },
      {
        path: 'device-management',
        name: 'DeviceManagement',
        component: () => import('../views/DeviceManagement.vue'),
        meta: {
          title: '设备状态监控',
          requiresAuth: true
        }
      },
      {
        path: 'device-info-management',
        name: 'DeviceInfoManagement',
        component: () => import('../views/DeviceInfoManagement.vue'),
        meta: {
          title: '设备信息管理',
          requiresAuth: true
        }
      },
      {
        path: 'data-export',
        name: 'DataExport',
        component: () => import('../views/DataExport.vue'),
        meta: {
          title: '数据报表导出',
          requiresAuth: true
        }
      }
    ]
  }
]

const router = createRouter({
  history: createWebHashHistory(),
  routes
})

// 路由守卫
router.beforeEach((to, from, next) => {
  // 检查是否需要登录
  if (to.meta.requiresAuth) {
    const userInfo = sessionStorage.getItem('userInfo')
    if (!userInfo) {
      // 未登录，跳转到登录页
      next('/')
      return
    }
  }
  
  // 如果已登录用户访问登录页，跳转到主页
  if (to.path === '/') {
    const userInfo = sessionStorage.getItem('userInfo')
    if (userInfo) {
      next('/main/home')
      return
    }
  }
  
  next()
})

export default router