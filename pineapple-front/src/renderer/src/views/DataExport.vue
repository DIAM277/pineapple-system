<template>
  <div class="data-export-container">
    <!-- 页面标题 -->
    <div class="page-header">
      <h2>数据报表导出</h2>
    </div>

    <!-- 导出配置 -->
    <el-card class="export-config-card" shadow="never">
      <template #header>
        <div class="card-header">
          <span>导出配置</span>
        </div>
      </template>

      <el-form
        ref="exportFormRef"
        :model="exportForm"
        :rules="exportRules"
        label-width="120px"
        class="export-form"
      >
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="报表类型" prop="reportType">
              <el-select
                v-model="exportForm.reportType"
                placeholder="请选择报表类型"
                style="width: 100%"
                @change="handleReportTypeChange"
              >
                <el-option label="采收数据报表" value="harvest" />
                <el-option label="设备监控报表" value="device" />
                <el-option label="质量分析报表" value="quality" />
                <el-option label="效率统计报表" value="efficiency" />
                <el-option label="综合分析报表" value="comprehensive" />
              </el-select>
            </el-form-item>
          </el-col>

          <el-col :span="12">
            <el-form-item label="导出格式" prop="exportFormat">
              <el-select
                v-model="exportForm.exportFormat"
                placeholder="请选择导出格式"
                style="width: 100%"
              >
                <el-option label="Excel (.xlsx)" value="xlsx" />
                <el-option label="CSV (.csv)" value="csv" />
                <el-option label="PDF (.pdf)" value="pdf" />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="时间范围" prop="dateRange">
              <el-date-picker
                v-model="exportForm.dateRange"
                type="daterange"
                range-separator="至"
                start-placeholder="开始日期"
                end-placeholder="结束日期"
                format="YYYY-MM-DD"
                value-format="YYYY-MM-DD"
                style="width: 100%"
              />
            </el-form-item>
          </el-col>

          <el-col :span="12">
            <el-form-item label="设备筛选" prop="deviceFilter">
              <el-select
                v-model="exportForm.deviceFilter"
                multiple
                placeholder="请选择设备（可多选）"
                style="width: 100%"
              >
                <el-option label="DEVICE-001" value="DEVICE-001" />
                <el-option label="DEVICE-002" value="DEVICE-002" />
                <el-option label="DEVICE-003" value="DEVICE-003" />
                <el-option label="DEVICE-004" value="DEVICE-004" />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row :gutter="20" v-if="exportForm.reportType">
          <el-col :span="24">
            <el-form-item label="包含字段">
              <el-checkbox-group v-model="exportForm.includeFields">
                <el-checkbox
                  v-for="field in availableFields"
                  :key="field.value"
                  :label="field.value"
                >
                  {{ field.label }}
                </el-checkbox>
              </el-checkbox-group>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="报表名称" prop="reportName">
              <el-input v-model="exportForm.reportName" placeholder="请输入报表名称" />
            </el-form-item>
          </el-col>

          <el-col :span="12">
            <el-form-item label="报表描述">
              <el-input v-model="exportForm.description" placeholder="请输入报表描述（可选）" />
            </el-form-item>
          </el-col>
        </el-row>

        <el-form-item>
          <el-button type="primary" @click="handleExport" :loading="exportLoading" :icon="Download">
            立即导出
          </el-button>
          <el-button @click="handlePreview" :icon="View">预览数据</el-button>
          <el-button @click="handleReset" :icon="Refresh">重置</el-button>
        </el-form-item>
      </el-form>
    </el-card>

    <!-- 导出历史 -->
    <el-card class="export-history-card" shadow="never">
      <template #header>
        <div class="card-header">
          <span>导出历史</span>
          <el-button type="primary" size="small" @click="loadExportHistory" :icon="Refresh"
            >刷新</el-button
          >
        </div>
      </template>

      <el-table
        :data="exportHistory"
        v-loading="historyLoading"
        stripe
        border
        style="width: 100%"
        :header-cell-style="{ background: '#f5f7fa', color: '#606266' }"
      >
        <el-table-column prop="reportName" label="报表名称" min-width="200" />
        <el-table-column prop="reportType" label="报表类型" min-width="150">
          <template #default="{ row }">
            {{ getReportTypeText(row.reportType) }}
          </template>
        </el-table-column>
        <el-table-column prop="exportFormat" label="导出格式" width="120">
          <template #default="{ row }">
            <el-tag :type="getFormatTagType(row.exportFormat)">{{
              row.exportFormat.toUpperCase()
            }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="dateRange" label="时间范围" min-width="200">
          <template #default="{ row }"> {{ row.startDate }} 至 {{ row.endDate }} </template>
        </el-table-column>
        <el-table-column prop="fileSize" label="文件大小" width="120" />
        <el-table-column prop="status" label="状态" width="100">
          <template #default="{ row }">
            <el-tag :type="getStatusTagType(row.status)">
              {{ getStatusText(row.status) }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="createTime" label="创建时间" width="180">
          <template #default="{ row }">
            {{ formatDateTime(row.createTime) }}
          </template>
        </el-table-column>
        <el-table-column prop="creator" label="创建人" width="100" />
        <el-table-column label="操作" width="180" fixed="right">
          <template #default="{ row }">
            <div class="action-buttons">
              <el-button
                type="primary"
                size="small"
                @click="handleDownload(row)"
                :icon="Download"
                :disabled="row.status !== 'completed'"
              >
                下载
              </el-button>
              <el-button
                type="danger"
                size="small"
                @click="handleDeleteHistory(row)"
                :icon="Delete"
              >
                删除
              </el-button>
            </div>
          </template>
        </el-table-column>
      </el-table>

      <!-- 分页 -->
      <div class="pagination-container">
        <el-pagination
          v-model:current-page="historyPagination.pageNo"
          v-model:page-size="historyPagination.pageSize"
          :page-sizes="[10, 20, 50, 100]"
          :total="historyPagination.totalCount"
          layout="total, sizes, prev, pager, next, jumper"
          @size-change="handleHistorySizeChange"
          @current-change="handleHistoryCurrentChange"
        />
      </div>
    </el-card>

    <!-- 数据预览对话框 -->
    <el-dialog
      v-model="previewDialogVisible"
      title="数据预览"
      width="90%"
      :before-close="handlePreviewDialogClose"
    >
      <div class="preview-info">
        <el-alert
          title="预览信息"
          :description="`报表类型：${getReportTypeText(exportForm.reportType)} | 时间范围：${exportForm.dateRange?.[0]} 至 ${exportForm.dateRange?.[1]} | 预计导出 ${previewData.length} 条记录`"
          type="info"
          :closable="false"
        />
      </div>

      <el-table
        :data="previewData"
        v-loading="previewLoading"
        stripe
        border
        style="width: 100%; margin-top: 16px"
        max-height="400"
        :header-cell-style="{ background: '#f5f7fa', color: '#606266' }"
      >
        <el-table-column
          v-for="column in previewColumns"
          :key="column.prop"
          :prop="column.prop"
          :label="column.label"
          :width="column.width"
        />
      </el-table>

      <template #footer>
        <span class="dialog-footer">
          <el-button @click="handlePreviewDialogClose">关闭</el-button>
          <el-button type="primary" @click="handleExportFromPreview" :loading="exportLoading"
            >确认导出</el-button
          >
        </span>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, reactive, computed, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { Download, View, Refresh, Delete } from '@element-plus/icons-vue'
import request from '../utils/Request'

// 响应式数据
const exportLoading = ref(false)
const historyLoading = ref(false)
const previewLoading = ref(false)
const previewDialogVisible = ref(false)
const exportHistory = ref([])
const previewData = ref([])
const previewColumns = ref([])
const exportFormRef = ref()

// 导出表单
const exportForm = reactive({
  reportType: '',
  exportFormat: 'xlsx',
  dateRange: [],
  deviceFilter: [],
  includeFields: [],
  reportName: '',
  description: ''
})

// 表单验证规则
const exportRules = {
  reportType: [{ required: true, message: '请选择报表类型', trigger: 'change' }],
  exportFormat: [{ required: true, message: '请选择导出格式', trigger: 'change' }],
  dateRange: [{ required: true, message: '请选择时间范围', trigger: 'change' }],
  reportName: [{ required: true, message: '请输入报表名称', trigger: 'blur' }]
}

// 历史记录分页
const historyPagination = reactive({
  pageNo: 1,
  pageSize: 10,
  totalCount: 0
})

// 可用字段配置
const fieldConfigs = {
  harvest: [
    { label: '采收日期', value: 'harvestDate' },
    { label: '采收批次', value: 'harvestBatch' },
    { label: '设备编号', value: 'deviceNo' },
    { label: '总重量', value: 'totalWeight' },
    { label: '总数量', value: 'totalCount' },
    { label: '工作时长', value: 'workingHours' },
    { label: '质量等级', value: 'qualityLevel' },
    { label: '操作员', value: 'operator' }
  ],
  device: [
    { label: '设备编号', value: 'deviceNo' },
    { label: '设备名称', value: 'deviceName' },
    { label: '设备状态', value: 'status' },
    { label: '温度', value: 'temperature' },
    { label: '湿度', value: 'humidity' },
    { label: '工作时长', value: 'workingHours' },
    { label: '最后在线时间', value: 'lastOnlineTime' }
  ],
  quality: [
    { label: '检测日期', value: 'testDate' },
    { label: '批次号', value: 'batchNo' },
    { label: '质量等级', value: 'qualityLevel' },
    { label: '合格率', value: 'passRate' },
    { label: '平均重量', value: 'avgWeight' },
    { label: '检测员', value: 'inspector' }
  ],
  efficiency: [
    { label: '统计日期', value: 'statDate' },
    { label: '设备编号', value: 'deviceNo' },
    { label: '采收效率', value: 'efficiency' },
    { label: '工作时长', value: 'workingHours' },
    { label: '产量', value: 'output' },
    { label: '操作员', value: 'operator' }
  ],
  comprehensive: [
    { label: '统计日期', value: 'statDate' },
    { label: '总产量', value: 'totalOutput' },
    { label: '平均效率', value: 'avgEfficiency' },
    { label: '设备利用率', value: 'deviceUtilization' },
    { label: '质量合格率', value: 'qualityRate' },
    { label: '成本效益', value: 'costEfficiency' }
  ]
}

// 计算可用字段
const availableFields = computed(() => {
  return fieldConfigs[exportForm.reportType] || []
})

// 页面加载时获取数据
onMounted(() => {
  loadExportHistory()
})

// 报表类型改变
const handleReportTypeChange = () => {
  exportForm.includeFields = []
  // 自动生成报表名称
  const typeText = getReportTypeText(exportForm.reportType)
  const today = new Date().toISOString().split('T')[0]
  exportForm.reportName = `${typeText}_${today}`
}

// 获取报表类型文本
const getReportTypeText = (type) => {
  const texts = {
    harvest: '采收数据报表',
    device: '设备监控报表',
    quality: '质量分析报表',
    efficiency: '效率统计报表',
    comprehensive: '综合分析报表'
  }
  return texts[type] || '未知类型'
}

// 根据后端数字类型获取前端字符串类型
const getReportTypeKey = (typeNum) => {
  const typeMap = {
    1: 'harvest',
    2: 'harvest',
    3: 'harvest',
    4: 'device',
    5: 'device',
    6: 'efficiency',
    7: 'efficiency',
    8: 'comprehensive'
  }
  return typeMap[typeNum] || 'harvest'
}

// 根据后端数字格式获取前端字符串格式
const getFormatKey = (formatNum) => {
  const formatMap = {
    1: 'pdf',
    2: 'xlsx',
    3: 'csv',
    4: 'pdf'
  }
  return formatMap[formatNum] || 'xlsx'
}

// 根据前端字符串类型获取后端数字类型
const getReportTypeNumber = (typeKey) => {
  const typeMap = {
    'harvest': 1,
    'device': 4,
    'quality': 5,
    'efficiency': 6,
    'comprehensive': 8
  }
  return typeMap[typeKey] || 1
}

// 根据前端字符串格式获取后端数字格式
const getFormatNumber = (formatKey) => {
  const formatMap = {
    'pdf': 1,
    'xlsx': 2,
    'csv': 3
  }
  return formatMap[formatKey] || 2
}

// 获取格式标签类型
const getFormatTagType = (format) => {
  const types = { xlsx: 'success', csv: 'warning', pdf: 'danger' }
  return types[format] || 'info'
}

// 获取状态标签类型
const getStatusTagType = (status) => {
  const types = { completed: 'success', processing: 'warning', failed: 'danger' }
  return types[status] || 'info'
}

// 获取状态文本
const getStatusText = (status) => {
  const texts = { completed: '已完成', processing: '处理中', failed: '失败' }
  return texts[status] || '未知'
}

// 导出数据
const handleExport = async () => {
  if (!exportFormRef.value) return

  try {
    await exportFormRef.value.validate()

    if (exportForm.includeFields.length === 0) {
      ElMessage.warning('请至少选择一个包含字段')
      return
    }

    exportLoading.value = true

    // 构建导出数据
    const exportData = {
      reportName: exportForm.reportName,
      reportType: getReportTypeNumber(exportForm.reportType),
      exportFormat: getFormatNumber(exportForm.exportFormat),
      exporter: '当前用户', // 这里应该从用户信息中获取
      dataScope: 1, // 默认全部数据
      exportStatus: 1 // 默认已导出
    }

    const response = await request({
      url: '/reportExport/add',
      method: 'POST',
      params: exportData,
      dataType: 'json'
    })

    if (response.code === 200) {
      ElMessage.success('导出任务已提交，请在导出历史中查看进度')
      loadExportHistory()
      handleReset()
    } else {
      ElMessage.error('导出失败：' + (response.info || '未知错误'))
    }
  } catch (error) {
    console.error('导出失败:', error)
    ElMessage.error('导出失败，请稍后重试')
  } finally {
    exportLoading.value = false
  }
}

// 预览数据
const handlePreview = async () => {
  if (!exportFormRef.value) return

  try {
    await exportFormRef.value.validate()

    if (exportForm.includeFields.length === 0) {
      ElMessage.warning('请至少选择一个包含字段')
      return
    }

    previewLoading.value = true
    previewDialogVisible.value = true

    // 模拟预览数据加载
    await new Promise((resolve) => setTimeout(resolve, 1000))

    // 根据报表类型生成预览数据
    generatePreviewData()
  } catch (error) {
    console.error('预览失败:', error)
    previewDialogVisible.value = false
  } finally {
    previewLoading.value = false
  }
}

// 生成预览数据
const generatePreviewData = () => {
  const mockData = {
    harvest: [
      {
        harvestDate: '2024-08-01',
        harvestBatch: 'BATCH-001',
        deviceNo: 'DEVICE-001',
        totalWeight: 1250.5,
        totalCount: 1500,
        workingHours: 180,
        qualityLevel: '优质',
        operator: '张三'
      },
      {
        harvestDate: '2024-08-02',
        harvestBatch: 'BATCH-002',
        deviceNo: 'DEVICE-002',
        totalWeight: 980.3,
        totalCount: 1200,
        workingHours: 150,
        qualityLevel: '良好',
        operator: '李四'
      }
    ],
    device: [
      {
        deviceNo: 'DEVICE-001',
        deviceName: '采收机器人A1',
        status: '工作中',
        temperature: 25.6,
        humidity: 68.5,
        workingHours: 156.5,
        lastOnlineTime: '2025-01-11 14:50:25'
      }
    ]
  }

  const data = mockData[exportForm.reportType] || []

  // 根据选择的字段过滤数据
  previewData.value = data.map((item) => {
    const filteredItem = {}
    exportForm.includeFields.forEach((field) => {
      if (item.hasOwnProperty(field)) {
        filteredItem[field] = item[field]
      }
    })
    return filteredItem
  })

  // 生成表格列
  previewColumns.value = exportForm.includeFields.map((field) => {
    const fieldConfig = availableFields.value.find((f) => f.value === field)
    return {
      prop: field,
      label: fieldConfig?.label || field,
      width: 150
    }
  })
}

// 从预览导出
const handleExportFromPreview = () => {
  previewDialogVisible.value = false
  handleExport()
}

// 重置表单
const handleReset = () => {
  if (exportFormRef.value) {
    exportFormRef.value.resetFields()
  }
  Object.assign(exportForm, {
    reportType: '',
    exportFormat: 'xlsx',
    dateRange: [],
    deviceFilter: [],
    includeFields: [],
    reportName: '',
    description: ''
  })
}

// 加载导出历史
const loadExportHistory = async () => {
  historyLoading.value = true
  try {
    const params = {
      pageNo: historyPagination.pageNo,
      pageSize: historyPagination.pageSize
    }

    const response = await request({
      url: '/reportExport/loadDataList',
      method: 'GET',
      params: params
    })

    if (response.code === 200) {
      exportHistory.value = response.data.list.map((item) => ({
        id: item.id,
        reportName: item.reportName,
        reportType: getReportTypeKey(item.reportType),
        exportFormat: getFormatKey(item.exportFormat),
        startDate: item.createTime ? item.createTime.split(' ')[0] : '',
        endDate: item.exportTime ? item.exportTime.split(' ')[0] : '',
        fileSize: '未知',
        status: item.exportStatus === 1 ? 'completed' : 'failed',
        createTime: item.createTime,
        creator: item.exporter
      }))
      historyPagination.totalCount = response.data.totalCount
    }
  } catch (error) {
    console.error('加载导出历史失败:', error)
    ElMessage.error('加载导出历史失败')
  } finally {
    historyLoading.value = false
  }
}

// 下载文件
const handleDownload = (row) => {
  ElMessage.success(`开始下载：${row.reportName}`)
  // 这里应该实现实际的文件下载逻辑
}

// 删除历史记录
const handleDeleteHistory = async (row) => {
  try {
    await ElMessageBox.confirm(`确定要删除报表 "${row.reportName}" 吗？`, '提示', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    })

    const response = await request({
      url: '/reportExport/deleteReportExportById',
      method: 'POST',
      params: { id: row.id }
    })

    if (response.code === 200) {
      ElMessage.success('删除成功')
      loadExportHistory()
    } else {
      ElMessage.error('删除失败：' + (response.info || '未知错误'))
    }
  } catch (error) {
    if (error !== 'cancel') {
      console.error('删除失败:', error)
      ElMessage.error('删除失败，请稍后重试')
    }
  }
}

// 历史记录分页大小改变
const handleHistorySizeChange = (size) => {
  historyPagination.pageSize = size
  historyPagination.pageNo = 1
  loadExportHistory()
}

// 历史记录当前页改变
const handleHistoryCurrentChange = (page) => {
  historyPagination.pageNo = page
  loadExportHistory()
}

// 关闭预览对话框
const handlePreviewDialogClose = () => {
  previewDialogVisible.value = false
  previewData.value = []
  previewColumns.value = []
}

// 格式化日期时间
const formatDateTime = (dateTime) => {
  if (!dateTime) return ''
  return dateTime.replace('T', ' ').substring(0, 19)
}
</script>

<style scoped>
.data-export-container {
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

.export-config-card {
  margin-bottom: 20px;
}

.export-form {
  padding: 10px 0;
}

.export-history-card {
  flex: 1;
  display: flex;
  flex-direction: column;
  min-height: 0;
}

.export-history-card :deep(.el-card__body) {
  flex: 1;
  display: flex;
  flex-direction: column;
  padding: 20px;
  min-height: 0;
  overflow: hidden;
}

.export-history-card :deep(.el-table) {
  flex: 1;
  overflow: auto;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  font-weight: 600;
}

.pagination-container {
  margin-top: 16px;
  display: flex;
  justify-content: flex-end;
}

.preview-info {
  margin-bottom: 16px;
}

.dialog-footer {
  display: flex;
  justify-content: flex-end;
  gap: 12px;
}

:deep(.el-checkbox-group) {
  display: flex;
  flex-wrap: wrap;
  gap: 16px;
}

:deep(.el-checkbox) {
  margin-right: 0;
}

.action-buttons {
  display: flex;
  gap: 4px;
  align-items: center;
  flex-wrap: nowrap;
}

.action-buttons .el-button {
  padding: 4px 8px;
  font-size: 12px;
}
</style>
