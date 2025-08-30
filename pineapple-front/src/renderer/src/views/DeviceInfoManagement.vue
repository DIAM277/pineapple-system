<template>
  <div class="device-info-management-container">
    <!-- 页面标题 -->
    <div class="page-header">
      <h2>设备信息管理</h2>
    </div>

    <!-- 设备状态概览 -->
    <el-row :gutter="20" class="overview-row">
      <el-col :span="6">
        <el-card class="overview-card in-use" shadow="hover">
          <div class="overview-content">
            <div class="overview-icon">
              <el-icon size="32"><Tools /></el-icon>
            </div>
            <div class="overview-info">
              <div class="overview-value">{{ deviceStats.inUse }}</div>
              <div class="overview-label">在用设备</div>
            </div>
          </div>
        </el-card>
      </el-col>

      <el-col :span="6">
        <el-card class="overview-card idle" shadow="hover">
          <div class="overview-content">
            <div class="overview-icon">
              <el-icon size="32"><Clock /></el-icon>
            </div>
            <div class="overview-info">
              <div class="overview-value">{{ deviceStats.idle }}</div>
              <div class="overview-label">闲置设备</div>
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
              <div class="overview-label">维修设备</div>
            </div>
          </div>
        </el-card>
      </el-col>

      <el-col :span="6">
        <el-card class="overview-card scrapped" shadow="hover">
          <div class="overview-content">
            <div class="overview-icon">
              <el-icon size="32"><Delete /></el-icon>
            </div>
            <div class="overview-info">
              <div class="overview-value">{{ deviceStats.scrapped }}</div>
              <div class="overview-label">报废设备</div>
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

        <el-form-item label="设备状态">
          <el-select v-model="searchForm.deviceStatus" placeholder="请选择设备状态" clearable>
            <el-option label="在用" :value="1" />
            <el-option label="闲置" :value="2" />
            <el-option label="维修" :value="3" />
            <el-option label="报废" :value="4" />
          </el-select>
        </el-form-item>

        <el-form-item label="保养状态">
          <el-select v-model="searchForm.maintainStatus" placeholder="请选择保养状态" clearable>
            <el-option label="正常" :value="1" />
            <el-option label="过期" :value="2" />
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
        <el-table-column prop="deviceMode1" label="设备型号" width="120" />
        <el-table-column prop="purchaseDate" label="购买日期" width="120">
          <template #default="{ row }">
            {{ formatDate(row.purchaseDate) }}
          </template>
        </el-table-column>
        <el-table-column prop="serviceLife" label="使用年限" width="100" />
        <el-table-column prop="deviceStatus" label="设备状态" width="100">
          <template #default="{ row }">
            <el-tag :type="getDeviceStatusTagType(row.deviceStatus)">
              {{ getDeviceStatusText(row.deviceStatus) }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="maintainStatus" label="保养状态" width="100">
          <template #default="{ row }">
            <el-tag :type="getMaintainStatusTagType(row.maintainStatus)">
              {{ getMaintainStatusText(row.maintainStatus) }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="lastMaintainDate" label="上次保养日期" width="140">
          <template #default="{ row }">
            {{ formatDate(row.lastMaintainDate) }}
          </template>
        </el-table-column>
        <el-table-column prop="nextMaintainDate" label="下次保养日期" width="140">
          <template #default="{ row }">
            {{ formatDate(row.nextMaintainDate) }}
          </template>
        </el-table-column>
        <el-table-column label="操作" width="200" fixed="right">
          <template #default="{ row }">
            <el-button type="primary" size="small" @click="handleEdit(row)" :icon="Edit"
              >编辑</el-button
            >
            <el-button type="danger" size="small" @click="handleDelete(row)" :icon="Delete"
              >删除</el-button
            >
          </template>
        </el-table-column>
      </el-table>

      <!-- 分页 -->
      <div class="pagination-container">
        <el-pagination
          :current-page="pagination.pageNo"
          :page-size="pagination.pageSize"
          :page-sizes="[10, 20, 50, 100]"
          :total="pagination.totalCount"
          layout="total, sizes, prev, pager, next, jumper"
          @size-change="handleSizeChange"
          @current-change="handleCurrentChange"
        />
      </div>
    </el-card>

    <!-- 编辑设备对话框 -->
    <el-dialog
      v-model="editDialogVisible"
      :title="isEdit ? '编辑设备' : '添加设备'"
      width="600px"
      :before-close="handleDialogClose"
    >
      <el-form ref="formRef" :model="form" :rules="formRules" label-width="100px">
        <el-form-item label="设备编号" prop="deviceNo">
          <el-input v-model="form.deviceNo" placeholder="请输入设备编号" :disabled="isEdit" />
        </el-form-item>

        <el-form-item label="设备名称" prop="deviceName">
          <el-input v-model="form.deviceName" placeholder="请输入设备名称" />
        </el-form-item>

        <el-form-item label="设备型号" prop="deviceMode1">
          <el-input v-model="form.deviceMode1" placeholder="请输入设备型号" />
        </el-form-item>

        <el-form-item label="购买日期" prop="purchaseDate">
          <el-date-picker
            v-model="form.purchaseDate"
            type="date"
            placeholder="请选择购买日期"
            style="width: 100%"
            format="YYYY-MM-DD"
            value-format="YYYY-MM-DD"
          />
        </el-form-item>

        <el-form-item label="使用年限" prop="serviceLife">
          <el-input-number
            v-model="form.serviceLife"
            :min="1"
            :max="50"
            style="width: 100%"
            placeholder="请输入使用年限"
          />
        </el-form-item>

        <el-form-item label="设备状态" prop="deviceStatus">
          <el-select v-model="form.deviceStatus" placeholder="请选择设备状态" style="width: 100%">
            <el-option label="在用" :value="1" />
            <el-option label="闲置" :value="2" />
            <el-option label="维修" :value="3" />
            <el-option label="报废" :value="4" />
          </el-select>
        </el-form-item>

        <el-form-item label="保养状态" prop="maintainStatus">
          <el-select v-model="form.maintainStatus" placeholder="请选择保养状态" style="width: 100%">
            <el-option label="正常" :value="1" />
            <el-option label="过期" :value="2" />
          </el-select>
        </el-form-item>

        <el-form-item label="上次保养日期" prop="lastMaintainDate">
          <el-date-picker
            v-model="form.lastMaintainDate"
            type="date"
            placeholder="请选择上次保养日期"
            style="width: 100%"
            format="YYYY-MM-DD"
            value-format="YYYY-MM-DD"
          />
        </el-form-item>

        <el-form-item label="下次保养日期" prop="nextMaintainDate">
          <el-date-picker
            v-model="form.nextMaintainDate"
            type="date"
            placeholder="请选择下次保养日期"
            style="width: 100%"
            format="YYYY-MM-DD"
            value-format="YYYY-MM-DD"
          />
        </el-form-item>
      </el-form>

      <template #footer>
        <span class="dialog-footer">
          <el-button @click="handleDialogClose">取消</el-button>
          <el-button type="primary" @click="handleSubmit" :loading="submitLoading">
            {{ isEdit ? '更新' : '添加' }}
          </el-button>
        </span>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import {
  Refresh,
  Plus,
  Search,
  Edit,
  Delete,
  Tools,
  Clock,
  Setting
} from '@element-plus/icons-vue'
import request from '../utils/Request'

// 响应式数据
const loading = ref(false)
const deviceList = ref([])
const editDialogVisible = ref(false)
const isEdit = ref(false)
const submitLoading = ref(false)
const formRef = ref()

// 设备统计数据
const deviceStats = reactive({
  inUse: 0,
  idle: 0,
  maintenance: 0,
  scrapped: 0
})

// 搜索表单
const searchForm = reactive({
  deviceNo: '',
  deviceName: '',
  deviceStatus: null,
  maintainStatus: null
})

// 分页数据
const pagination = reactive({
  pageNo: 1,
  pageSize: 10,
  totalCount: 0
})

// 表单数据
const form = reactive({
  id: null,
  deviceNo: '',
  deviceName: '',
  deviceMode1: '',
  purchaseDate: '',
  serviceLife: null,
  deviceStatus: null,
  maintainStatus: null,
  lastMaintainDate: '',
  nextMaintainDate: ''
})

// 表单验证规则
const formRules = {
  deviceNo: [{ required: true, message: '请输入设备编号', trigger: 'blur' }],
  deviceName: [{ required: true, message: '请输入设备名称', trigger: 'blur' }],
  deviceMode1: [{ required: true, message: '请输入设备型号', trigger: 'blur' }],
  purchaseDate: [{ required: true, message: '请选择购买日期', trigger: 'change' }],
  serviceLife: [{ required: true, message: '请输入使用年限', trigger: 'blur' }],
  deviceStatus: [{ required: true, message: '请选择设备状态', trigger: 'change' }],
  maintainStatus: [{ required: true, message: '请选择保养状态', trigger: 'change' }]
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
      deviceStatus: searchForm.deviceStatus,
      maintainStatus: searchForm.maintainStatus
    }

    const response = await request({
      url: '/deviceManage/loadDataList',
      params: params
    })

    if (response && response.code === 200) {
      deviceList.value = response.data.list || []
      pagination.totalCount = response.data.totalCount || 0
      updateDeviceStats()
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

// 更新设备统计数据
const updateDeviceStats = () => {
  deviceStats.inUse = deviceList.value.filter(device => device.deviceStatus === 1).length
  deviceStats.idle = deviceList.value.filter(device => device.deviceStatus === 2).length
  deviceStats.maintenance = deviceList.value.filter(device => device.deviceStatus === 3).length
  deviceStats.scrapped = deviceList.value.filter(device => device.deviceStatus === 4).length
}

// 获取设备状态标签类型
const getDeviceStatusTagType = (status) => {
  const types = { 1: 'success', 2: 'info', 3: 'warning', 4: 'danger' }
  return types[status] || 'info'
}

// 获取设备状态文本
const getDeviceStatusText = (status) => {
  const texts = { 1: '在用', 2: '闲置', 3: '维修', 4: '报废' }
  return texts[status] || '未知'
}

// 获取保养状态标签类型
const getMaintainStatusTagType = (status) => {
  const types = { 1: 'success', 2: 'danger' }
  return types[status] || 'info'
}

// 获取保养状态文本
const getMaintainStatusText = (status) => {
  const texts = { 1: '正常', 2: '过期' }
  return texts[status] || '未知'
}

// 格式化日期
const formatDate = (date) => {
  if (!date) return '-'
  return new Date(date).toLocaleDateString('zh-CN')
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
    deviceStatus: null,
    maintainStatus: null
  })
  pagination.pageNo = 1
  loadDeviceList()
}

// 刷新
const handleRefresh = () => {
  loadDeviceList()
}

// 添加设备
const handleAddDevice = () => {
  resetForm()
  isEdit.value = false
  editDialogVisible.value = true
}

// 编辑设备
const handleEdit = (device) => {
  Object.assign(form, {
    id: device.id,
    deviceNo: device.deviceNo,
    deviceName: device.deviceName,
    deviceMode1: device.deviceMode1,
    purchaseDate: device.purchaseDate,
    serviceLife: device.serviceLife,
    deviceStatus: device.deviceStatus,
    maintainStatus: device.maintainStatus,
    lastMaintainDate: device.lastMaintainDate,
    nextMaintainDate: device.nextMaintainDate
  })
  isEdit.value = true
  editDialogVisible.value = true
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
      url: '/deviceManage/deleteDeviceManageById',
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

// 关闭对话框
const handleDialogClose = () => {
  editDialogVisible.value = false
  formRef.value?.resetFields()
  resetForm()
}

// 提交表单
const handleSubmit = async () => {
  try {
    await formRef.value?.validate()
    submitLoading.value = true

    const url = isEdit.value 
      ? `/deviceManage/updateDeviceManageById?id=${form.id}`
      : '/deviceManage/add'
    
    const requestData = {
      deviceNo: form.deviceNo,
      deviceName: form.deviceName,
      deviceMode1: form.deviceMode1,
      purchaseDate: form.purchaseDate,
      serviceLife: form.serviceLife,
      deviceStatus: form.deviceStatus,
      maintainStatus: form.maintainStatus,
      lastMaintainDate: form.lastMaintainDate,
      nextMaintainDate: form.nextMaintainDate
    }

    const response = await request({
      url: url,
      params: requestData,
      dataType: 'json'
    })

    if (response && response.code === 200) {
      ElMessage.success(isEdit.value ? '更新成功' : '添加成功')
      handleDialogClose()
      loadDeviceList()
    } else if (response) {
      ElMessage.error(response.info || (isEdit.value ? '更新失败' : '添加失败'))
    }
  } catch (error) {
    console.error('提交失败:', error)
    ElMessage.error(isEdit.value ? '更新失败' : '添加失败')
  } finally {
    submitLoading.value = false
  }
}

// 重置表单
const resetForm = () => {
  Object.assign(form, {
    id: null,
    deviceNo: '',
    deviceName: '',
    deviceMode1: '',
    purchaseDate: '',
    serviceLife: null,
    deviceStatus: null,
    maintainStatus: null,
    lastMaintainDate: '',
    nextMaintainDate: ''
  })
}
</script>

<style scoped>
.device-info-management-container {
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

.overview-card.in-use .overview-icon {
  background: linear-gradient(135deg, #67c23a 0%, #85ce61 100%);
}

.overview-card.idle .overview-icon {
  background: linear-gradient(135deg, #409eff 0%, #66b1ff 100%);
}

.overview-card.maintenance .overview-icon {
  background: linear-gradient(135deg, #e6a23c 0%, #eebe77 100%);
}

.overview-card.scrapped .overview-icon {
  background: linear-gradient(135deg, #f56c6c 0%, #f78989 100%);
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
  padding: 16px;
  background-color: #f8f9fa;
  border-radius: 4px;
}

.pagination-container {
  display: flex;
  justify-content: flex-end;
  margin-top: 16px;
  padding: 16px 0;
}

.dialog-footer {
  display: flex;
  justify-content: flex-end;
  gap: 12px;
}
</style>