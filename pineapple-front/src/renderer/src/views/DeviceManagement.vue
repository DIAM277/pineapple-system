<template>
  <div class="device-management-container">
    <!-- 页面标题 -->
    <div class="page-header">
      <h2>设备数据监控</h2>
    </div>

    <!-- 设备状态概览 -->
    <el-row :gutter="20" class="overview-row">
      <el-col :span="6">
        <el-card class="overview-card online" shadow="hover">
          <div class="overview-content">
            <div class="overview-icon">
              <el-icon size="32"><Monitor /></el-icon>
            </div>
            <div class="overview-info">
              <div class="overview-value">{{ deviceStats.online }}</div>
              <div class="overview-label">在线设备</div>
            </div>
          </div>
        </el-card>
      </el-col>

      <el-col :span="6">
        <el-card class="overview-card offline" shadow="hover">
          <div class="overview-content">
            <div class="overview-icon">
              <el-icon size="32"><Warning /></el-icon>
            </div>
            <div class="overview-info">
              <div class="overview-value">{{ deviceStats.offline }}</div>
              <div class="overview-label">离线设备</div>
            </div>
          </div>
        </el-card>
      </el-col>

      <el-col :span="6">
        <el-card class="overview-card working" shadow="hover">
          <div class="overview-content">
            <div class="overview-icon">
              <el-icon size="32"><Tools /></el-icon>
            </div>
            <div class="overview-info">
              <div class="overview-value">{{ deviceStats.working }}</div>
              <div class="overview-label">工作中</div>
            </div>
          </div>
        </el-card>
      </el-col>

      <el-col :span="6">
        <el-card class="overview-card maintenance" shadow="hover">
          <div class="overview-content">
            <div class="overview-icon">
              <el-icon size="32"><Setting /></el-icon>
            </div>
            <div class="overview-info">
              <div class="overview-value">{{ deviceStats.maintenance }}</div>
              <div class="overview-label">维护中</div>
            </div>
          </div>
        </el-card>
      </el-col>
    </el-row>

    <!-- 设备列表 -->
    <el-card class="device-list-card" shadow="never">
      <template #header>
        <div class="card-header">
          <span>设备列表</span>
          <div class="header-actions">
            <el-button type="primary" size="small" @click="handleRefresh" :icon="Refresh"
              >刷新</el-button
            >
            <el-button type="success" size="small" @click="handleAddDevice" :icon="Plus"
              >添加设备</el-button
            >
          </div>
        </div>
      </template>

      <!-- 搜索表单 -->
      <el-form :model="searchForm" :inline="true" class="search-form">
        <el-form-item label="设备编号">
          <el-input v-model="searchForm.deviceNo" placeholder="请输入设备编号" clearable />
        </el-form-item>

        <el-form-item label="设备名称">
          <el-input v-model="searchForm.deviceName" placeholder="请输入设备名称" clearable />
        </el-form-item>

        <el-form-item label="在线状态">
          <el-select v-model="searchForm.onlineStatus" placeholder="请选择在线状态" clearable>
            <el-option label="在线" :value="1" />
            <el-option label="离线" :value="0" />
          </el-select>
        </el-form-item>

        <el-form-item>
          <el-button type="primary" @click="handleSearch" :icon="Search">查询</el-button>
          <el-button @click="handleReset" :icon="Refresh">重置</el-button>
        </el-form-item>
      </el-form>

      <!-- 设备表格 -->
      <el-table
        :data="deviceList"
        v-loading="loading"
        stripe
        border
        style="width: 100%"
        :header-cell-style="{ background: '#f5f7fa', color: '#606266' }"
      >
        <el-table-column prop="deviceNo" label="设备编号" width="120" />
        <el-table-column prop="deviceName" label="设备名称" min-width="150" />
        <el-table-column prop="onlineStatus" label="在线状态" width="100">
          <template #default="{ row }">
            <el-tag :type="getOnlineStatusTagType(row.onlineStatus)">
              {{ getOnlineStatusText(row.onlineStatus) }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="runningStatus" label="运行状态" width="100">
          <template #default="{ row }">
            <el-tag :type="getRunningStatusTagType(row.runningStatus)">
              {{ getRunningStatusText(row.runningStatus) }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="battery" label="电量(%)" width="100" />
        <el-table-column prop="oilConsumption" label="油耗量(L)" width="120" />
        <el-table-column prop="workDuration" label="工作时长(小时)" width="140" />
        <el-table-column prop="lastOnlineTime" label="最后在线时间" min-width="160">
          <template #default="{ row }">
            {{ formatDateTime(row.lastOnlineTime) }}
          </template>
        </el-table-column>
        <el-table-column label="操作" width="200" fixed="right">
          <template #default="{ row }">
            <div class="table-actions">
              <el-button type="primary" size="small" @click="handleEdit(row)" :icon="Edit">
                修改
              </el-button>
              <el-button type="danger" size="small" @click="handleDelete(row)" :icon="Delete">
                删除
              </el-button>
            </div>
          </template>
        </el-table-column>
      </el-table>

      <!-- 分页 -->
      <div class="pagination-container">
        <el-pagination
          v-model:current-page="pagination.pageNo"
          v-model:page-size="pagination.pageSize"
          :page-sizes="[10, 20, 50, 100]"
          :total="pagination.totalCount"
          layout="total, sizes, prev, pager, next, jumper"
          @size-change="handleSizeChange"
          @current-change="handleCurrentChange"
        />
      </div>
    </el-card>

    <!-- 设备修改对话框 -->
    <el-dialog
      v-model="editDialogVisible"
      title="修改设备"
      width="600px"
      :before-close="handleEditDialogClose"
    >
      <el-form ref="editFormRef" :model="editForm" :rules="editFormRules" label-width="100px">
        <el-form-item label="设备编号" prop="deviceNo">
          <el-input v-model="editForm.deviceNo" placeholder="请输入设备编号" disabled />
        </el-form-item>

        <el-form-item label="设备名称" prop="deviceName">
          <el-input v-model="editForm.deviceName" placeholder="请输入设备名称" />
        </el-form-item>

        <el-form-item label="在线状态" prop="onlineStatus">
          <el-select
            v-model="editForm.onlineStatus"
            placeholder="请选择在线状态"
            style="width: 100%"
          >
            <el-option label="在线" :value="1" />
            <el-option label="离线" :value="0" />
          </el-select>
        </el-form-item>

        <el-form-item label="运行状态" prop="runningStatus">
          <el-select
            v-model="editForm.runningStatus"
            placeholder="请选择运行状态"
            style="width: 100%"
          >
            <el-option label="空闲" :value="0" />
            <el-option label="工作" :value="1" />
            <el-option label="维护" :value="2" />
            <el-option label="故障" :value="3" />
          </el-select>
        </el-form-item>

        <el-form-item label="电量(%)" prop="battery">
          <el-input-number
            v-model="editForm.battery"
            :min="0"
            :max="100"
            :precision="2"
            style="width: 100%"
          />
        </el-form-item>

        <el-form-item label="油耗量(L)" prop="oilConsumption">
          <el-input-number
            v-model="editForm.oilConsumption"
            :min="0"
            :precision="2"
            style="width: 100%"
          />
        </el-form-item>

        <el-form-item label="工作时长(小时)" prop="workDuration">
          <el-input-number v-model="editForm.workDuration" :min="0" style="width: 100%" />
        </el-form-item>
      </el-form>

      <template #footer>
        <span class="dialog-footer">
          <el-button @click="handleEditDialogClose">取消</el-button>
          <el-button type="primary" @click="handleEditSubmit" :loading="editLoading"
            >确定</el-button
          >
        </span>
      </template>
    </el-dialog>

    <!-- 添加设备对话框 -->
    <el-dialog
      v-model="addDialogVisible"
      title="添加设备"
      width="600px"
      :before-close="handleAddDialogClose"
    >
      <el-form ref="addFormRef" :model="addForm" :rules="addFormRules" label-width="100px">
        <el-form-item label="设备编号" prop="deviceNo">
          <el-input v-model="addForm.deviceNo" placeholder="请输入设备编号" />
        </el-form-item>

        <el-form-item label="设备名称" prop="deviceName">
          <el-input v-model="addForm.deviceName" placeholder="请输入设备名称" />
        </el-form-item>

        <el-form-item label="在线状态" prop="onlineStatus">
          <el-select
            v-model="addForm.onlineStatus"
            placeholder="请选择在线状态"
            style="width: 100%"
          >
            <el-option label="在线" :value="1" />
            <el-option label="离线" :value="0" />
          </el-select>
        </el-form-item>

        <el-form-item label="运行状态" prop="runningStatus">
          <el-select
            v-model="addForm.runningStatus"
            placeholder="请选择运行状态"
            style="width: 100%"
          >
            <el-option label="空闲" :value="0" />
            <el-option label="工作" :value="1" />
            <el-option label="维护" :value="2" />
            <el-option label="故障" :value="3" />
          </el-select>
        </el-form-item>

        <el-form-item label="电量(%)" prop="battery">
          <el-input-number
            v-model="addForm.battery"
            :min="0"
            :max="100"
            :precision="2"
            style="width: 100%"
          />
        </el-form-item>

        <el-form-item label="油耗量(L)" prop="oilConsumption">
          <el-input-number
            v-model="addForm.oilConsumption"
            :min="0"
            :precision="2"
            style="width: 100%"
          />
        </el-form-item>

        <el-form-item label="工作时长(小时)" prop="workDuration">
          <el-input-number v-model="addForm.workDuration" :min="0" style="width: 100%" />
        </el-form-item>
      </el-form>

      <template #footer>
        <span class="dialog-footer">
          <el-button @click="handleAddDialogClose">取消</el-button>
          <el-button type="primary" @click="handleAddSubmit" :loading="addLoading">确定</el-button>
        </span>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted, nextTick } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import {
  Monitor,
  Warning,
  Tools,
  Setting,
  Refresh,
  Plus,
  Search,
  Edit,
  Delete
} from '@element-plus/icons-vue'
import * as echarts from 'echarts'
import request from '../utils/Request'

// 响应式数据
const loading = ref(false)
const deviceList = ref([])
const editDialogVisible = ref(false)
const addDialogVisible = ref(false)
const editForm = reactive({
  id: null,
  deviceNo: '',
  deviceName: '',
  onlineStatus: null,
  runningStatus: null,
  battery: 0,
  oilConsumption: 0,
  workDuration: 0
})
const editLoading = ref(false)
const addLoading = ref(false)
const editFormRef = ref()
const addFormRef = ref()

// 设备统计数据
const deviceStats = reactive({
  online: 0,
  offline: 0,
  working: 0,
  maintenance: 0
})

// 计算设备统计数据
const calculateDeviceStats = () => {
  const stats = {
    online: 0,
    offline: 0,
    working: 0,
    maintenance: 0
  }

  deviceList.value.forEach((device) => {
    // 统计在线/离线状态
    if (device.onlineStatus === 1) {
      stats.online++
    } else {
      stats.offline++
    }

    // 统计运行状态
    if (device.runningStatus === 1) {
      stats.working++
    } else if (device.runningStatus === 2) {
      stats.maintenance++
    }
  })

  Object.assign(deviceStats, stats)
}

// 搜索表单
const searchForm = reactive({
  deviceNo: '',
  deviceName: '',
  onlineStatus: null
})

// 分页数据
const pagination = reactive({
  pageNo: 1,
  pageSize: 10,
  totalCount: 0
})

// 添加设备表单
const addForm = reactive({
  deviceNo: '',
  deviceName: '',
  onlineStatus: null,
  runningStatus: null,
  battery: null,
  oilConsumption: null,
  workDuration: null
})

// 表单验证规则
const addFormRules = {
  deviceNo: [{ required: true, message: '请输入设备编号', trigger: 'blur' }],
  deviceName: [{ required: true, message: '请输入设备名称', trigger: 'blur' }],
  onlineStatus: [{ required: true, message: '请选择在线状态', trigger: 'change' }],
  runningStatus: [{ required: true, message: '请选择运行状态', trigger: 'change' }],
  battery: [{ required: true, message: '请输入电量', trigger: 'blur' }],
  oilConsumption: [{ required: true, message: '请输入油耗量', trigger: 'blur' }],
  workDuration: [{ required: true, message: '请输入工作时长', trigger: 'blur' }]
}

// 修改设备表单验证规则
const editFormRules = {
  deviceName: [{ required: true, message: '请输入设备名称', trigger: 'blur' }],
  onlineStatus: [{ required: true, message: '请选择在线状态', trigger: 'change' }],
  runningStatus: [{ required: true, message: '请选择运行状态', trigger: 'change' }]
}

// 页面加载时获取数据
onMounted(() => {
  loadDeviceList()
})

// 加载设备列表
const loadDeviceList = async () => {
  loading.value = true
  try {
    const params = {
      pageNo: pagination.pageNo,
      pageSize: pagination.pageSize,
      deviceNoFuzzy: searchForm.deviceNo,
      deviceNameFuzzy: searchForm.deviceName,
      onlineStatus: searchForm.onlineStatus
    }

    const response = await request({
      url: '/deviceInfo/loadDataList',
      params: params
    })

    if (response && response.code === 200) {
      deviceList.value = response.data.list || []
      pagination.totalCount = response.data.totalCount || 0
      calculateDeviceStats() // 计算设备统计数据
    } else if (response) {
      ElMessage.error(response.info || '加载设备列表失败')
    }
  } catch (error) {
    console.error('加载设备列表失败:', error)
    ElMessage.error('加载设备列表失败')
  } finally {
    loading.value = false
  }
}

// 获取在线状态标签类型
const getOnlineStatusTagType = (status) => {
  const types = { 0: 'danger', 1: 'success' }
  return types[status] || 'info'
}

// 获取在线状态文本
const getOnlineStatusText = (status) => {
  const texts = { 0: '离线', 1: '在线' }
  return texts[status] || '未知'
}

// 获取运行状态标签类型
const getRunningStatusTagType = (status) => {
  const types = { 0: 'info', 1: 'success', 2: 'warning', 3: 'danger' }
  return types[status] || 'info'
}

// 获取运行状态文本
const getRunningStatusText = (status) => {
  const texts = { 0: '空闲', 1: '工作', 2: '维护', 3: '故障' }
  return texts[status] || '未知'
}

// 格式化日期时间
const formatDateTime = (dateTime) => {
  if (!dateTime) return '-'
  const date = new Date(dateTime)
  return date.toLocaleString('zh-CN', {
    year: 'numeric',
    month: '2-digit',
    day: '2-digit',
    hour: '2-digit',
    minute: '2-digit',
    second: '2-digit'
  })
}

// 搜索
const handleSearch = () => {
  pagination.pageNo = 1
  loadDeviceList()
}

// 重置
const handleReset = () => {
  Object.assign(searchForm, {
    deviceNo: '',
    deviceName: '',
    onlineStatus: null
  })
  pagination.pageNo = 1
  loadDeviceList()
}

// 刷新
const handleRefresh = () => {
  loadDeviceList()
}

// 修改设备
const handleEdit = (device) => {
  editForm.id = device.id
  editForm.deviceNo = device.deviceNo
  editForm.deviceName = device.deviceName
  editForm.onlineStatus = device.onlineStatus
  editForm.runningStatus = device.runningStatus
  editForm.battery = device.battery || 0
  editForm.oilConsumption = device.oilConsumption || 0
  editForm.workDuration = device.workDuration || 0
  editDialogVisible.value = true
}

// 维护设备
const handleMaintenance = async (row) => {
  try {
    await ElMessageBox.confirm(`确定要对设备 "${row.deviceName}" 进行维护操作吗？`, '提示', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    })

    ElMessage.success('设备已进入维护状态')
    loadDeviceList()
  } catch {
    // 用户取消
  }
}

// 删除设备
const handleDelete = async (row) => {
  try {
    await ElMessageBox.confirm(`确定要删除设备 "${row.deviceName}" 吗？`, '提示', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    })

    const response = await request({
      url: '/deviceInfo/deleteDeviceInfoById',
      params: { id: row.id }
    })

    if (response && response.code === 200) {
      ElMessage.success('删除成功')
      loadDeviceList()
    } else if (response) {
      ElMessage.error(response.info || '删除失败')
    }
  } catch (error) {
    if (error !== 'cancel') {
      console.error('删除失败:', error)
      ElMessage.error('删除失败')
    }
  }
}

// 添加设备
const handleAddDevice = () => {
  resetAddForm()
  addDialogVisible.value = true
}

// 分页大小改变
const handleSizeChange = (size) => {
  pagination.pageSize = size
  pagination.pageNo = 1
  loadDeviceList()
}

// 当前页改变
const handleCurrentChange = (page) => {
  pagination.pageNo = page
  loadDeviceList()
}

// 关闭修改对话框
const handleEditDialogClose = () => {
  editDialogVisible.value = false
  editFormRef.value?.resetFields()
}

// 提交修改
const handleEditSubmit = async () => {
  try {
    await editFormRef.value?.validate()
    editLoading.value = true

    const response = await request({
      url: `/deviceInfo/updateDeviceInfoById?id=${editForm.id}`,
      params: {
        deviceNo: editForm.deviceNo,
        deviceName: editForm.deviceName,
        onlineStatus: editForm.onlineStatus,
        runningStatus: editForm.runningStatus,
        battery: editForm.battery,
        oilConsumption: editForm.oilConsumption,
        workDuration: editForm.workDuration
      },
      dataType: 'json'
    })

    if (response && response.code === 200) {
      ElMessage.success('修改成功')
      handleEditDialogClose()
      loadDeviceList()
    } else if (response) {
      ElMessage.error(response.info || '修改失败')
    }
  } catch (error) {
    console.error('修改设备失败:', error)
    ElMessage.error('修改失败')
  } finally {
    editLoading.value = false
  }
}

// 关闭添加对话框
const handleAddDialogClose = () => {
  addDialogVisible.value = false
  resetAddForm()
  if (addFormRef.value) {
    addFormRef.value.resetFields()
  }
}

// 提交添加表单
const handleAddSubmit = async () => {
  if (!addFormRef.value) return

  try {
    await addFormRef.value.validate()
    addLoading.value = true

    const response = await request({
      url: '/deviceInfo/add',
      params: addForm,
      dataType: 'json'
    })

    if (response && response.code === 200) {
      ElMessage.success('添加成功')
      handleAddDialogClose()
      loadDeviceList()
    } else if (response) {
      ElMessage.error(response.info || '添加失败')
    }
  } catch (error) {
    console.error('添加失败:', error)
    ElMessage.error('添加失败')
  } finally {
    addLoading.value = false
  }
}

// 重置添加表单
const resetAddForm = () => {
  Object.assign(addForm, {
    deviceNo: '',
    deviceName: '',
    onlineStatus: null,
    runningStatus: null,
    battery: null,
    oilConsumption: null,
    workDuration: null
  })
}
</script>

<style scoped>
.device-management-container {
  height: 100%;
  display: flex;
  flex-direction: column;
}

.page-header {
  margin-bottom: 16px;
}

.page-header h2 {
  margin: 0;
  color: #303133;
  font-size: 20px;
  font-weight: 600;
}

.overview-row {
  margin-bottom: 20px;
}

.overview-card {
  border-radius: 8px;
  transition: all 0.3s;
}

.overview-card:hover {
  transform: translateY(-2px);
}

.overview-content {
  display: flex;
  align-items: center;
  padding: 10px 0;
}

.overview-icon {
  width: 60px;
  height: 60px;
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  margin-right: 16px;
  color: white;
}

.overview-card.online .overview-icon {
  background: linear-gradient(135deg, #67c23a 0%, #85ce61 100%);
}

.overview-card.offline .overview-icon {
  background: linear-gradient(135deg, #f56c6c 0%, #f78989 100%);
}

.overview-card.working .overview-icon {
  background: linear-gradient(135deg, #e6a23c 0%, #eebe77 100%);
}

.overview-card.maintenance .overview-icon {
  background: linear-gradient(135deg, #909399 0%, #b1b3b8 100%);
}

.overview-info {
  flex: 1;
}

.overview-value {
  font-size: 24px;
  font-weight: bold;
  color: #303133;
  margin-bottom: 4px;
}

.overview-label {
  font-size: 14px;
  color: #909399;
}

.device-list-card {
  flex: 1;
  display: flex;
  flex-direction: column;
  min-height: 0;
}

.device-list-card :deep(.el-card__body) {
  flex: 1;
  display: flex;
  flex-direction: column;
  padding: 20px;
  min-height: 0;
  overflow: hidden;
}

.device-list-card :deep(.el-table) {
  flex: 1;
  overflow: auto;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  font-weight: 600;
}

.header-actions {
  display: flex;
  gap: 8px;
}

.search-form {
  margin-bottom: 16px;
}

.pagination-container {
  margin-top: 16px;
  display: flex;
  justify-content: flex-end;
}

.temp-high {
  color: #f56c6c;
  font-weight: bold;
}

.temp-low {
  color: #409eff;
  font-weight: bold;
}

.temp-normal {
  color: #67c23a;
}

.humidity-high {
  color: #e6a23c;
  font-weight: bold;
}

.humidity-low {
  color: #409eff;
  font-weight: bold;
}

.humidity-normal {
  color: #67c23a;
}

.device-detail {
  padding: 10px 0;
}

.dialog-footer {
  display: flex;
  justify-content: flex-end;
  gap: 12px;
}

.table-actions {
  display: flex;
  gap: 8px;
  flex-wrap: wrap;
  justify-content: flex-start;
}

.table-actions .el-button {
  margin: 0;
}
</style>
