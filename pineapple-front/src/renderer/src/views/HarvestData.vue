<template>
  <div class="harvest-config-container">
    <!-- 页面标题 -->
    <div class="page-header">
      <h2>采收数据采集</h2>
    </div>

    <!-- 查询表单 -->
    <el-card class="search-card" shadow="never">
      <el-form :model="searchForm" :inline="true" class="search-form">
        <el-form-item label="采收批次">
          <el-input v-model="searchForm.harvestBatch" placeholder="请输入采收批次" clearable />
        </el-form-item>

        <el-form-item label="设备编号">
          <el-input v-model="searchForm.deviceNo" placeholder="请输入设备编号" clearable />
        </el-form-item>

        <el-form-item label="采收日期">
          <el-date-picker
            v-model="searchForm.harvestDate"
            type="date"
            placeholder="请选择采收日期"
            format="YYYY-MM-DD"
            value-format="YYYY-MM-DD"
          />
        </el-form-item>

        <el-form-item>
          <el-button type="primary" @click="handleSearch" :icon="Search">查询</el-button>
          <el-button @click="handleReset" :icon="Refresh">重置</el-button>
          <el-button type="success" @click="handleAdd" :icon="Plus">新增</el-button>
        </el-form-item>
      </el-form>
    </el-card>

    <!-- 数据表格 -->
    <el-card class="table-card" shadow="never">
      <el-table
        :data="tableData"
        v-loading="loading"
        stripe
        border
        style="width: 100%"
        :header-cell-style="{ background: '#f5f7fa', color: '#606266' }"
      >
        <el-table-column prop="harvestDate" label="采收日期" width="120" />
        <el-table-column prop="harvestBatch" label="采收批次" min-width="150" />
        <el-table-column prop="deviceNo" label="设备编号" width="120" />
        <el-table-column prop="harvestWeight" label="采收重量(kg)" width="120">
          <template #default="{ row }">
            {{ row.harvestWeight?.toFixed(2) }}
          </template>
        </el-table-column>
        <el-table-column prop="avgFruitWeight" label="平均单果重(g)" width="120" />
        <el-table-column prop="harvestDuration" label="采收时长(分钟)" min-width="140" />
        <el-table-column prop="dataSource" label="数据来源" width="100">
          <template #default="{ row }">
            <el-tag :type="getDataSourceTagType(row.dataSource)">
              {{ getDataSourceText(row.dataSource) }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="dataStatus" label="数据状态" width="100">
          <template #default="{ row }">
            <el-tag :type="getDataStatusTagType(row.dataStatus)">
              {{ getDataStatusText(row.dataStatus) }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="operator" label="操作员" min-width="100" />
        <el-table-column prop="createTime" label="创建时间" width="180">
          <template #default="{ row }">
            {{ formatDateTime(row.createTime) }}
          </template>
        </el-table-column>
        <el-table-column label="操作" width="150" fixed="right">
          <template #default="{ row }">
            <div class="table-actions">
              <el-button type="primary" size="small" @click="handleEdit(row)" :icon="Edit">编辑</el-button>
              <el-button type="danger" size="small" @click="handleDelete(row)" :icon="Delete">删除</el-button>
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

    <!-- 新增/编辑对话框 -->
    <el-dialog
      v-model="dialogVisible"
      :title="dialogTitle"
      width="700px"
      :before-close="handleDialogClose"
    >
      <el-form ref="formRef" :model="formData" :rules="formRules" label-width="120px">
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="采收日期" prop="harvestDate">
              <el-date-picker
                v-model="formData.harvestDate"
                type="date"
                placeholder="请选择采收日期"
                format="YYYY-MM-DD"
                value-format="YYYY-MM-DD"
                style="width: 100%"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="采收批次" prop="harvestBatch">
              <el-input v-model="formData.harvestBatch" placeholder="请输入采收批次" />
            </el-form-item>
          </el-col>
        </el-row>

        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="设备编号" prop="deviceNo">
              <el-select v-model="formData.deviceNo" placeholder="请选择设备" style="width: 100%">
                <el-option label="DEVICE-001" value="DEVICE-001" />
                <el-option label="DEVICE-002" value="DEVICE-002" />
                <el-option label="DEVICE-003" value="DEVICE-003" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="采收重量" prop="harvestWeight">
              <el-input-number
                v-model="formData.harvestWeight"
                :min="0"
                :precision="2"
                placeholder="请输入采收重量"
                style="width: 100%"
              />
            </el-form-item>
          </el-col>
        </el-row>

        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="平均单果重" prop="avgFruitWeight">
              <el-input-number
                v-model="formData.avgFruitWeight"
                :min="0"
                placeholder="请输入平均单果重(g)"
                style="width: 100%"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="采收时长" prop="harvestDuration">
              <el-input-number
                v-model="formData.harvestDuration"
                :min="0"
                placeholder="请输入采收时长(分钟)"
                style="width: 100%"
              />
            </el-form-item>
          </el-col>
        </el-row>

        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="数据来源" prop="dataSource">
              <el-select
                v-model="formData.dataSource"
                placeholder="请选择数据来源"
                style="width: 100%"
              >
                <el-option label="自动" :value="1" />
                <el-option label="手动" :value="2" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="数据状态" prop="dataStatus">
              <el-select
                v-model="formData.dataStatus"
                placeholder="请选择数据状态"
                style="width: 100%"
              >
                <el-option label="已上传" :value="1" />
                <el-option label="已分析" :value="2" />
                <el-option label="已完成" :value="3" />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>

        <el-form-item label="操作员" prop="operator">
          <el-input v-model="formData.operator" placeholder="请输入操作员姓名" />
        </el-form-item>
      </el-form>

      <template #footer>
        <span class="dialog-footer">
          <el-button @click="handleDialogClose">取消</el-button>
          <el-button type="primary" @click="handleSubmit" :loading="submitLoading">确定</el-button>
        </span>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, reactive, computed, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { Search, Refresh, Plus, Edit, Delete } from '@element-plus/icons-vue'
import request from '../utils/Request'

// 响应式数据
const loading = ref(false)
const tableData = ref([])
const dialogVisible = ref(false)
const isEdit = ref(false)
const submitLoading = ref(false)
const formRef = ref()

// 搜索表单
const searchForm = reactive({
  harvestBatch: '',
  deviceNo: '',
  harvestDate: ''
})

// 分页数据
const pagination = reactive({
  pageNo: 1,
  pageSize: 10,
  totalCount: 0
})

// 表单数据
const formData = reactive({
  id: null,
  harvestDate: '',
  harvestBatch: '',
  deviceNo: '',
  harvestWeight: null,
  avgFruitWeight: null,
  harvestDuration: null,
  dataSource: null,
  dataStatus: null,
  operator: ''
})

// 表单验证规则
const formRules = {
  harvestDate: [{ required: true, message: '请选择采收日期', trigger: 'change' }],
  harvestBatch: [{ required: true, message: '请输入采收批次', trigger: 'blur' }],
  deviceNo: [{ required: true, message: '请选择设备', trigger: 'change' }],
  harvestWeight: [{ required: true, message: '请输入采收重量', trigger: 'blur' }],
  avgFruitWeight: [{ required: true, message: '请输入平均单果重', trigger: 'blur' }],
  harvestDuration: [{ required: true, message: '请输入采收时长', trigger: 'blur' }],
  dataSource: [{ required: true, message: '请选择数据来源', trigger: 'change' }],
  dataStatus: [{ required: true, message: '请选择数据状态', trigger: 'change' }],
  operator: [{ required: true, message: '请输入操作员姓名', trigger: 'blur' }]
}

// 计算属性
const dialogTitle = computed(() => (isEdit.value ? '编辑采收记录' : '新增采收记录'))

// 页面加载时获取数据
onMounted(() => {
  loadData()
})

// 加载数据
const loadData = async () => {
  loading.value = true
  try {
    const params = {
      pageNo: pagination.pageNo,
      pageSize: pagination.pageSize,
      harvestBatchFuzzy: searchForm.harvestBatch,
      deviceNoFuzzy: searchForm.deviceNo,
      harvestDate: searchForm.harvestDate
    }

    const response = await request({
      url: '/harvestData/loadDataList',
      params: params
    })

    if (response && response.code === 200) {
      tableData.value = response.data.list || []
      pagination.totalCount = response.data.totalCount || 0
    } else if (response) {
      ElMessage.error(response.info || '加载数据失败')
    }
  } catch (error) {
    console.error('加载数据失败:', error)
    ElMessage.error('加载数据失败')
  } finally {
    loading.value = false
  }
}

// 获取数据来源标签类型
const getDataSourceTagType = (source) => {
  const types = { 1: 'success', 2: 'primary' }
  return types[source] || 'info'
}

// 获取数据来源文本
const getDataSourceText = (source) => {
  const texts = { 1: '自动', 2: '手动' }
  return texts[source] || '未知'
}

// 获取数据状态标签类型
const getDataStatusTagType = (status) => {
  const types = { 1: 'warning', 2: 'primary', 3: 'success' }
  return types[status] || 'info'
}

// 获取数据状态文本
const getDataStatusText = (status) => {
  const texts = { 1: '已上传', 2: '已分析', 3: '已完成' }
  return texts[status] || '未知'
}

// 搜索
const handleSearch = () => {
  pagination.pageNo = 1
  loadData()
}

// 重置
const handleReset = () => {
  Object.assign(searchForm, {
    harvestBatch: '',
    deviceNo: '',
    harvestDate: ''
  })
  pagination.pageNo = 1
  loadData()
}

// 新增
const handleAdd = () => {
  isEdit.value = false
  resetFormData()
  dialogVisible.value = true
}

// 编辑
const handleEdit = (row) => {
  isEdit.value = true
  Object.assign(formData, row)
  dialogVisible.value = true
}

// 删除
const handleDelete = async (row) => {
  try {
    await ElMessageBox.confirm(`确定要删除采收记录 "${row.harvestBatch}" 吗？`, '提示', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    })

    const response = await request({
      url: '/harvestData/deleteHarvestDataById',
      params: { id: row.id }
    })

    if (response && response.code === 200) {
      ElMessage.success('删除成功')
      loadData()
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
  loadData()
}

// 当前页改变
const handleCurrentChange = (page) => {
  pagination.pageNo = page
  loadData()
}

// 关闭对话框
const handleDialogClose = () => {
  dialogVisible.value = false
  resetFormData()
  if (formRef.value) {
    formRef.value.resetFields()
  }
}

// 提交表单
const handleSubmit = async () => {
  if (!formRef.value) return

  try {
    await formRef.value.validate()
    submitLoading.value = true

    const action = isEdit.value ? '编辑' : '新增'
    let response

    if (isEdit.value) {
      // 编辑 - 需要在URL中传递id参数，在body中传递数据
      const updateData = { ...formData }
      delete updateData.id // 从body中移除id，因为id通过URL参数传递
      response = await request({
        url: `/harvestData/updateHarvestDataById?id=${formData.id}`,
        params: updateData,
        dataType: 'json'
      })
    } else {
      // 新增
      response = await request({
        url: '/harvestData/add',
        params: formData,
        dataType: 'json'
      })
    }

    if (response && response.code === 200) {
      ElMessage.success(`${action}成功`)
      handleDialogClose()
      loadData()
    } else if (response) {
      ElMessage.error(response.info || `${action}失败`)
    }
  } catch (error) {
    console.error('提交失败:', error)
    ElMessage.error('提交失败')
  } finally {
    submitLoading.value = false
  }
}

// 重置表单数据
const resetFormData = () => {
  Object.assign(formData, {
    id: null,
    harvestDate: '',
    harvestBatch: '',
    deviceNo: '',
    harvestWeight: null,
    avgFruitWeight: null,
    harvestDuration: null,
    dataSource: null,
    dataStatus: null,
    operator: ''
  })
}

// 格式化日期时间
const formatDateTime = (dateTime) => {
  if (!dateTime) return ''
  return dateTime.replace('T', ' ').substring(0, 19)
}
</script>

<style scoped>
.harvest-config-container {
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

.search-card {
  margin-bottom: 16px;
}

.search-form {
  margin-bottom: 0;
}

.table-card {
  flex: 1;
  display: flex;
  flex-direction: column;
  min-height: 0;
}

.table-card :deep(.el-card__body) {
  flex: 1;
  display: flex;
  flex-direction: column;
  padding: 20px;
  min-height: 0;
  overflow: hidden;
}

.table-card :deep(.el-table) {
  flex: 1;
  overflow: auto;
}

.pagination-container {
  margin-top: 16px;
  display: flex;
  justify-content: flex-end;
}

.dialog-footer {
  display: flex;
  justify-content: flex-end;
  gap: 12px;
}

.table-actions {
  display: flex;
  gap: 8px;
  align-items: center;
  justify-content: flex-start;
}

.table-actions .el-button {
  margin: 0;
}
</style>
