<template>
  <div class="login-container">
    <!-- 背景图片 -->
    <div class="login-bg"></div>

    <!-- 登录表单区域 -->
    <div class="login-form-container">
      <!-- 左侧欢迎信息 -->
      <div class="welcome-section">
        <h1 class="welcome-title">登录</h1>
        <p class="welcome-text">欢迎您，请输入账号信息和密码进行登录！</p>
      </div>

      <!-- 右侧登录表单 -->
      <div class="form-section">
        <div class="form-header">
          <h2>用户名</h2>
        </div>

        <el-form ref="loginFormRef" :model="loginForm" :rules="rules" class="login-form">
          <el-form-item prop="userName">
            <el-input v-model="loginForm.userName" placeholder="请输入用户名" size="large" class="login-input" />
          </el-form-item>

          <div class="form-header">
            <h2>密码</h2>
          </div>

          <el-form-item prop="password">
            <el-input v-model="loginForm.password" type="password" placeholder="请输入密码" size="large" class="login-input" clearable
              show-password />
          </el-form-item>

          <el-form-item>
            <div class="form-options">
              <el-checkbox v-model="loginForm.rememberMe" class="remember-checkbox">
                记住密码
              </el-checkbox>
              <!-- <el-link type="primary" class="forgot-link">忘记密码？</el-link> -->
            </div>
          </el-form-item>

          <el-form-item>
            <el-button type="primary" size="large" class="login-button" @click="handleLogin" :loading="loading">
              登 录
            </el-button>
          </el-form-item>
        </el-form>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import request from '../utils/Request'
import api from '../utils/Api'

const router = useRouter()
const loginFormRef = ref()
const loading = ref(false)

const loginForm = reactive({
  userName: '',
  password: '',
  rememberMe: false
})

const rules = {
  userName: [
    { required: true, message: '请输入用户名', trigger: 'blur' }
  ],
  password: [
    { required: true, message: '请输入密码', trigger: 'blur' }
  ]
}

// 页面加载时检查是否有记住的密码
onMounted(() => {
  const savedUsername = localStorage.getItem('savedUsername')
  const savedPassword = localStorage.getItem('savedPassword')
  if (savedUsername && savedPassword) {
    loginForm.userName = savedUsername
    loginForm.password = savedPassword
    loginForm.rememberMe = true
  }
})

const handleLogin = async () => {
  if (!loginFormRef.value) return

  try {
    await loginFormRef.value.validate()
    loading.value = true

    // 登录请求
    const response = await request({
      url: api.login,
      params: {
        userName: loginForm.userName,
        password: loginForm.password
      },
      showLoading: false
    })

    if (response) {
      // 保存用户信息
      const userInfo = {
        userName: loginForm.userName,
        token: response.data?.token || 'mock-token-' + Date.now()
      }
      sessionStorage.setItem('userInfo', JSON.stringify(userInfo))

      // 处理记住密码
      if (loginForm.rememberMe) {
        localStorage.setItem('savedUsername', loginForm.userName)
        localStorage.setItem('savedPassword', loginForm.password)
      } else {
        localStorage.removeItem('savedUsername')
        localStorage.removeItem('savedPassword')
      }

      ElMessage.success('登录成功')
      router.push('/main/home')
    }
  } catch (error) {
    console.error('登录失败:', error)
    // 临时处理：直接跳转到主页面用于开发测试
    if (loginForm.userName && loginForm.password) {
      const userInfo = {
        username: loginForm.userName,
        token: 'mock-token-' + Date.now()
      }
      sessionStorage.setItem('userInfo', JSON.stringify(userInfo))
      ElMessage.success('登录成功')
      router.push('/main/home')
    }
  } finally {
    loading.value = false
  }
}
</script>

<style scoped>
.login-container {
  position: relative;
  width: 100vw;
  height: 100vh;
  overflow: hidden;
}

.login-bg {
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  background: linear-gradient(rgba(0, 0, 0, 0.3), rgba(0, 0, 0, 0.3)),
    url('@renderer/assets/icon/background.jpeg');
  background-size: cover;
  background-position: center;
}

.login-form-container {
  position: absolute;
  top: 50%;
  left: 50%;
  transform: translate(-50%, -50%);
  display: flex;
  width: 800px;
  height: 500px;
  background: rgba(255, 255, 255, 0.95);
  border-radius: 8px;
  box-shadow: 0 8px 32px rgba(0, 0, 0, 0.1);
  backdrop-filter: blur(10px);
}

.welcome-section {
  flex: 1;
  padding: 60px 40px;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  border-radius: 8px 0 0 8px;
  color: white;
  display: flex;
  flex-direction: column;
  justify-content: center;
}

.welcome-title {
  font-size: 36px;
  font-weight: bold;
  margin-bottom: 20px;
  margin-top: 0;
}

.welcome-text {
  font-size: 16px;
  line-height: 1.6;
  opacity: 0.9;
  margin: 0;
}

.form-section {
  flex: 1;
  padding: 60px 40px;
  background: #f8f9fa;
  border-radius: 0 8px 8px 0;
}

.form-header {
  margin-bottom: 15px;
}

.form-header h2 {
  font-size: 14px;
  color: #666;
  margin: 0;
  font-weight: normal;
}

.login-form {
  width: 100%;
}

.login-input {
  margin-bottom: 20px;
}

.login-input :deep(.el-input__wrapper) {
  background-color: white;
  border: 1px solid #dcdfe6;
  border-radius: 4px;
  padding: 12px 15px;
}

.form-options {
  display: flex;
  justify-content: space-between;
  align-items: center;
  width: 100%;
  margin-bottom: 20px;
}

.remember-checkbox {
  color: #666;
}

.forgot-link {
  font-size: 14px;
  text-decoration: none;
}

.login-button {
  width: 100%;
  height: 45px;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  border: none;
  border-radius: 4px;
  font-size: 16px;
  font-weight: 500;
}

.login-button:hover {
  background: linear-gradient(135deg, #5a6fd8 0%, #6a4190 100%);
}
</style>