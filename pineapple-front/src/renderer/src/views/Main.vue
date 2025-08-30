<template>
  <div class="main-container">
    <el-container>
      <!-- 侧边栏 -->
      <el-aside width="200px" class="sidebar">
        <div class="logo-section">
          <div class="logo-icon">
            <svg viewBox="0 0 24 24" width="24" height="24">
              <path
                fill="#409EFF"
                d="M12 2C6.48 2 2 6.48 2 12s4.48 10 10 10 10-4.48 10-10S17.52 2 12 2zm-2 15l-5-5 1.41-1.41L10 14.17l7.59-7.59L19 8l-9 9z"
              />
            </svg>
          </div>
          <span class="logo-text">菠萝采收数据管理平台</span>
        </div>

        <el-menu
          :default-active="activeMenu"
          class="sidebar-menu"
          @select="handleMenuSelect"
          background-color="#2c3e50"
          text-color="#bdc3c7"
          active-text-color="#409EFF"
        >
          <el-menu-item index="/main/harvest-data">
            <el-icon><Document /></el-icon>
            <span>采收机配置</span>
          </el-menu-item>

          <el-menu-item index="/main/harvest-config">
            <el-icon><Setting /></el-icon>
            <span>采收数据采集</span>
          </el-menu-item>

          <el-menu-item index="/main/harvest-analysis">
            <el-icon><TrendCharts /></el-icon>
            <span>采收数据分析</span>
          </el-menu-item>

          <el-sub-menu index="device">
            <template #title>
              <el-icon><Monitor /></el-icon>
              <span>设备数据监控</span>
            </template>
            <el-menu-item index="/main/device-manage">
              <el-icon><Tools /></el-icon>
              <span>设备信息管理</span>
            </el-menu-item>
            <el-menu-item index="/main/device-info">
              <el-icon><DataBoard /></el-icon>
              <span>设备数据监控</span>
            </el-menu-item>
          </el-sub-menu>

          <el-menu-item index="/main/report-export">
            <el-icon><Download /></el-icon>
            <span>数据报表导出</span>
          </el-menu-item>
        </el-menu>
      </el-aside>

      <!-- 主内容区 -->
      <el-container>
        <!-- 顶部栏 -->
        <el-header class="header">
          <div class="header-left">
            <el-breadcrumb separator="/">
              <el-breadcrumb-item>{{ currentPageTitle }}</el-breadcrumb-item>
            </el-breadcrumb>
          </div>

          <div class="header-right">
            <el-dropdown @command="handleCommand">
              <span class="user-info">
                <el-avatar :size="32" :src="userAvatar" />
                <span class="username">{{ username }}</span>
                <el-icon class="el-icon--right"><ArrowDown /></el-icon>
              </span>
              <template #dropdown>
                <el-dropdown-menu>
                  <el-dropdown-item command="profile">个人中心</el-dropdown-item>
                  <el-dropdown-item command="settings">系统设置</el-dropdown-item>
                  <el-dropdown-item divided command="logout">退出登录</el-dropdown-item>
                </el-dropdown-menu>
              </template>
            </el-dropdown>
          </div>
        </el-header>

        <!-- 页面内容 -->
        <el-main class="main-content">
          <router-view />
        </el-main>
      </el-container>
    </el-container>
  </div>
</template>

<script setup>
import { ref, computed, watch, onMounted } from 'vue'
import { useRouter, useRoute } from 'vue-router'
import { ElMessage, ElMessageBox } from 'element-plus'
import {
  Document,
  Setting,
  TrendCharts,
  Monitor,
  Tools,
  DataBoard,
  Download,
  ArrowDown
} from '@element-plus/icons-vue'

const router = useRouter()
const route = useRoute()

const activeMenu = ref('/main/harvest-data')
const username = ref('管理员')
const userAvatar = ref('')

// 页面标题映射
const pageTitleMap = {
  '/main/harvest-data': '采收机配置',
  '/main/harvest-config': '采收数据采集',
  '/main/harvest-analysis': '采收数据分析',
  '/main/device-manage': '设备信息管理',
  '/main/device-info': '设备数据监控',
  '/main/report-export': '数据报表导出'
}

const currentPageTitle = computed(() => {
  return pageTitleMap[route.path] || '菠萝采收数据管理平台'
})

// 监听路由变化更新活跃菜单
watch(
  () => route.path,
  (newPath) => {
    activeMenu.value = newPath
  },
  { immediate: true }
)

// 获取用户信息
onMounted(() => {
  const userInfo = sessionStorage.getItem('userInfo')
  if (userInfo) {
    const user = JSON.parse(userInfo)
    username.value = user.username || '管理员'
  }
})

// 菜单选择处理
const handleMenuSelect = (index) => {
  router.push(index)
}

// 用户下拉菜单处理
const handleCommand = async (command) => {
  switch (command) {
    case 'profile':
      ElMessage.info('个人中心功能开发中')
      break
    case 'settings':
      ElMessage.info('系统设置功能开发中')
      break
    case 'logout':
      try {
        await ElMessageBox.confirm('确定要退出登录吗？', '提示', {
          confirmButtonText: '确定',
          cancelButtonText: '取消',
          type: 'warning'
        })

        // 清除用户信息
        sessionStorage.removeItem('userInfo')
        ElMessage.success('退出成功')
        router.push('/')
      } catch {
        // 用户取消退出
      }
      break
  }
}
</script>

<style scoped>
.main-container {
  height: 100vh;
}

.sidebar {
  background-color: #2c3e50;
  color: #bdc3c7;
}

.logo-section {
  display: flex;
  align-items: center;
  padding: 20px 16px;
  border-bottom: 1px solid #34495e;
  margin-bottom: 10px;
}

.logo-icon {
  width: 32px;
  height: 32px;
  margin-right: 12px;
  display: flex;
  align-items: center;
  justify-content: center;
  background: #409eff;
  border-radius: 6px;
}

.logo-text {
  font-size: 14px;
  font-weight: 600;
  color: #ecf0f1;
  line-height: 1.2;
}

.sidebar-menu {
  border: none;
}

.sidebar-menu :deep(.el-menu-item) {
  height: 48px;
  line-height: 48px;
  margin: 4px 8px;
  border-radius: 6px;
}

.sidebar-menu :deep(.el-menu-item:hover) {
  background-color: #34495e !important;
}

.sidebar-menu :deep(.el-menu-item.is-active) {
  background-color: #409eff !important;
  color: #ffffff !important;
}

.sidebar-menu :deep(.el-sub-menu__title) {
  height: 48px;
  line-height: 48px;
  margin: 4px 8px;
  border-radius: 6px;
}

.sidebar-menu :deep(.el-sub-menu__title:hover) {
  background-color: #34495e !important;
}

.header {
  background-color: #ffffff;
  border-bottom: 1px solid #e4e7ed;
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 0 24px;
}

.header-left {
  flex: 1;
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
  background-color: #f5f7fa;
}

.username {
  margin-left: 8px;
  margin-right: 4px;
  font-size: 14px;
  color: #606266;
}

.main-content {
  background-color: #f5f7fa;
  padding: 24px;
  overflow-y: auto;
}

:deep(.el-breadcrumb__inner) {
  font-weight: 600;
  color: #303133;
}
</style>
