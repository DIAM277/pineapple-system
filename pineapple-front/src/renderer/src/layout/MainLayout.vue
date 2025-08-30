<template>
  <div class="main-layout">
    <!-- 侧边栏 -->
    <div class="sidebar" :class="{ collapsed: isCollapsed }">
      <div class="sidebar-header">
        <div class="logo">
          <img
            src="../assets/icon/pineapple.png"
            alt="Logo"
            v-if="!isCollapsed"
          />
          <span class="logo-text" v-if="!isCollapsed">菠萝采收机系统</span>
        </div>
        <el-button
          class="collapse-btn"
          :icon="isCollapsed ? 'Expand' : 'Fold'"
          @click="toggleSidebar"
          text
        />
      </div>

      <el-menu
        :default-active="activeMenu"
        class="sidebar-menu"
        :collapse="isCollapsed"
        :unique-opened="true"
        router
      >
        <el-menu-item index="/main/home">
          <el-icon><House /></el-icon>
          <span>首页</span>
        </el-menu-item>

        <el-menu-item index="/main/harvest-data">
          <el-icon><DataBoard /></el-icon>
          <span>采收数据采集</span>
        </el-menu-item>

        <el-menu-item index="/main/harvest-config">
          <el-icon><Setting /></el-icon>
          <span>采收机配置</span>
        </el-menu-item>

        <el-menu-item index="/main/harvest-analysis">
          <el-icon><TrendCharts /></el-icon>
          <span>采收数据分析</span>
        </el-menu-item>

        <el-menu-item index="/main/harvest-effect">
          <el-icon><DataBoard /></el-icon>
          <span>采收效果</span>
        </el-menu-item>

        <el-menu-item index="/main/device-management">
          <el-icon><Monitor /></el-icon>
          <span>设备状态监控</span>
        </el-menu-item>

        <el-menu-item index="/main/device-info-management">
          <el-icon><Setting /></el-icon>
          <span>设备信息管理</span>
        </el-menu-item>

        <el-menu-item index="/main/data-export">
          <el-icon><Download /></el-icon>
          <span>数据报表导出</span>
        </el-menu-item>
      </el-menu>
    </div>

    <!-- 主内容区域 -->
    <div class="main-content">
      <!-- 顶部栏 -->
      <div class="header">
        <div class="header-left">
          <el-breadcrumb separator="/">
            <el-breadcrumb-item :to="{ path: '/main' }">首页</el-breadcrumb-item>
            <el-breadcrumb-item>{{ currentPageTitle }}</el-breadcrumb-item>
          </el-breadcrumb>
        </div>

        <div class="header-right">
          <el-dropdown @command="handleCommand">
            <div class="user-info">
              <el-avatar :size="32" :src="userAvatar">
                <el-icon><User /></el-icon>
              </el-avatar>
              <span class="username">{{ userInfo.username || '用户' }}</span>
              <el-icon class="dropdown-icon"><ArrowDown /></el-icon>
            </div>
            <template #dropdown>
              <el-dropdown-menu>
                <el-dropdown-item command="profile">
                  <el-icon><User /></el-icon>
                  个人信息
                </el-dropdown-item>
                <el-dropdown-item command="settings">
                  <el-icon><Setting /></el-icon>
                  系统设置
                </el-dropdown-item>
                <el-dropdown-item divided command="logout">
                  <el-icon><SwitchButton /></el-icon>
                  退出登录
                </el-dropdown-item>
              </el-dropdown-menu>
            </template>
          </el-dropdown>
        </div>
      </div>

      <!-- 页面内容 -->
      <div class="content">
        <router-view />
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import { useRouter, useRoute } from 'vue-router'
import { ElMessage, ElMessageBox } from 'element-plus'
import {
  House,
  DataBoard,
  Setting,
  TrendCharts,
  Monitor,
  Download,
  User,
  ArrowDown,
  SwitchButton,
  Expand,
  Fold
} from '@element-plus/icons-vue'

const router = useRouter()
const route = useRoute()

// 侧边栏折叠状态
const isCollapsed = ref(false)

// 用户信息
const userInfo = ref({
  username: '',
  avatar: ''
})

// 用户头像
const userAvatar = computed(() => {
  return userInfo.value.avatar || ''
})

// 当前激活的菜单
const activeMenu = computed(() => {
  return route.path
})

// 当前页面标题
const currentPageTitle = computed(() => {
  const titleMap = {
    '/main/home': '首页',
    '/main/harvest-data': '采收数据采集',
    '/main/harvest-config': '采收机配置',
    '/main/harvest-analysis': '采收数据分析',
    '/main/harvest-effect': '采收效果',
    '/main/device-management': '设备状态监控',
    '/main/device-info-management': '设备信息管理',
    '/main/data-export': '数据报表导出'
  }
  return titleMap[route.path] || '首页'
})

// 切换侧边栏
const toggleSidebar = () => {
  isCollapsed.value = !isCollapsed.value
  localStorage.setItem('sidebarCollapsed', isCollapsed.value.toString())
}

// 处理用户下拉菜单命令
const handleCommand = (command) => {
  switch (command) {
    case 'profile':
      ElMessage.info('个人信息功能开发中')
      break
    case 'settings':
      ElMessage.info('系统设置功能开发中')
      break
    case 'logout':
      handleLogout()
      break
  }
}

// 退出登录
const handleLogout = () => {
  ElMessageBox.confirm('确定要退出登录吗？', '提示', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning'
  })
    .then(() => {
      sessionStorage.removeItem('userInfo')
      ElMessage.success('退出登录成功')
      router.push('/')
    })
    .catch(() => {
      // 取消退出
    })
}

// 页面加载时初始化
onMounted(() => {
  // 恢复侧边栏状态
  const savedCollapsed = localStorage.getItem('sidebarCollapsed')
  if (savedCollapsed !== null) {
    isCollapsed.value = savedCollapsed === 'true'
  }

  // 获取用户信息
  const savedUserInfo = localStorage.getItem('userInfo')
  if (savedUserInfo) {
    userInfo.value = JSON.parse(savedUserInfo)
  }
})
</script>

<style scoped>
.main-layout {
  position: fixed;
  top: 0;
  left: 0;
  width: 100vw;
  height: 100vh;
  display: flex;
  background-color: #f0f2f5;
  overflow: hidden;
}

.sidebar {
  width: 250px;
  background-color: #001529;
  transition: width 0.3s;
  display: flex;
  flex-direction: column;
}

.sidebar.collapsed {
  width: 64px;
}

.sidebar-header {
  height: 64px;
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 0 16px;
  border-bottom: 1px solid #1f1f1f;
}

.logo {
  display: flex;
  align-items: center;
  color: white;
}

.logo img {
  width: 32px;
  height: 32px;
  margin-right: 12px;
}

.logo-text {
  font-size: 18px;
  font-weight: 600;
  white-space: nowrap;
}

.collapse-btn {
  color: #ffffff;
  border: none;
  background: transparent;
}

.collapse-btn:hover {
  background-color: rgba(255, 255, 255, 0.1);
}

.sidebar-menu {
  flex: 1;
  border: none;
  background-color: #001529;
}

:deep(.el-menu-item) {
  color: rgba(255, 255, 255, 0.65);
}

:deep(.el-menu-item:hover) {
  background-color: #1890ff;
  color: #ffffff;
}

:deep(.el-menu-item.is-active) {
  background-color: #1890ff;
  color: #ffffff;
}

:deep(.el-menu-item .el-icon) {
  margin-right: 8px;
}

.main-content {
  flex: 1;
  display: flex;
  flex-direction: column;
  overflow: hidden;
  min-width: 0;
}

.header {
  height: 64px;
  background-color: #ffffff;
  border-bottom: 1px solid #e8e8e8;
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 0 24px;
  box-shadow: 0 1px 4px rgba(0, 21, 41, 0.08);
}

.header-left {
  display: flex;
  align-items: center;
}

.header-right {
  display: flex;
  align-items: center;
}

.user-info {
  display: flex;
  align-items: center;
  cursor: pointer;
  padding: 8px 12px;
  border-radius: 6px;
  transition: background-color 0.3s;
}

.user-info:hover {
  background-color: #f5f5f5;
}

.username {
  margin: 0 8px;
  font-size: 14px;
  color: #333;
}

.dropdown-icon {
  font-size: 12px;
  color: #999;
}

.content {
  flex: 1;
  padding: 24px;
  overflow-y: auto;
  background-color: #f0f2f5;
}

:deep(.el-breadcrumb__inner) {
  color: #666;
}

:deep(.el-breadcrumb__inner.is-link) {
  color: #1890ff;
}

:deep(.el-breadcrumb__inner.is-link:hover) {
  color: #40a9ff;
}
</style>
