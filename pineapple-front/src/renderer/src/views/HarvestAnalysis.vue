<template>
  <div class="harvest-analysis-container">
    <!-- 页面标题 -->
    <div class="page-header">
      <h2>采收数据分析</h2>
    </div>

    <!-- 搜索条件 -->
    <el-card class="search-card" shadow="never">
      <el-form
        ref="searchFormRef"
        :model="searchForm"
        :inline="true"
        class="search-form"
        label-width="80px"
      >
        <el-form-item label="采收批次">
          <el-input
            v-model="searchForm.harvestBatch"
            placeholder="请输入"
            clearable
            style="width: 200px"
          />
        </el-form-item>

        <el-form-item label="设备编号">
          <el-input
            v-model="searchForm.deviceNo"
            placeholder="请输入"
            clearable
            style="width: 200px"
          />
        </el-form-item>

        <el-form-item label="采收趋势">
          <el-select
            v-model="searchForm.harvestTrend"
            placeholder="请选择"
            clearable
            style="width: 200px"
          >
            <el-option label="上升" value="1" />
            <el-option label="平稳" value="2" />
            <el-option label="下降" value="3" />
          </el-select>
        </el-form-item>

        <el-form-item label="产量区间">
          <el-select
            v-model="searchForm.yieldInterval"
            placeholder="请选择"
            clearable
            style="width: 200px"
          >
            <el-option label="低产" value="1" />
            <el-option label="中产" value="2" />
            <el-option label="高产" value="3" />
          </el-select>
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
        <el-table-column prop="id" label="序号" width="80" />
        <el-table-column prop="createTime" label="日期" min-width="120">
          <template #default="{ row }">
            {{ row.createTime ? row.createTime.split(' ')[0] : '' }}
          </template>
        </el-table-column>
        <el-table-column prop="harvestBatch" label="采收批次" min-width="120" />
        <el-table-column prop="deviceNo" label="设备编号" min-width="120" />
        <el-table-column prop="totalHarvest" label="总采收重量(kg)" min-width="150" />
        <el-table-column prop="avgHarvestEfficiency" label="平均采收效率(kg/h)" min-width="180" />
        <el-table-column prop="faultCount" label="故障次数" min-width="120" />
        <el-table-column prop="harvestTrend" label="采收趋势" min-width="120">
          <template #default="{ row }">
            <el-tag :type="getHarvestTrendTagType(row.harvestTrend)">
              {{ getHarvestTrendText(row.harvestTrend) }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="yieldInterval" label="产量区间" min-width="120">
          <template #default="{ row }">
            <el-tag :type="getYieldIntervalTagType(row.yieldInterval)">
              {{ getYieldIntervalText(row.yieldInterval) }}
            </el-tag>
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
      :title="isEdit ? '编辑采收数据分析' : '新增采收数据分析'"
      width="600px"
      :before-close="handleDialogClose"
    >
      <el-form ref="formRef" :model="formData" :rules="formRules" label-width="140px">
        <el-form-item label="日期" prop="createTime">
          <el-date-picker
            v-model="formData.createTime"
            type="date"
            placeholder="请选择日期"
            format="YYYY-MM-DD"
            value-format="YYYY-MM-DD"
            style="width: 100%"
          />
        </el-form-item>

        <el-form-item label="采收批次" prop="harvestBatch">
          <el-input v-model="formData.harvestBatch" placeholder="请输入采收批次" />
        </el-form-item>

        <el-form-item label="设备编号" prop="deviceNo">
          <el-input v-model="formData.deviceNo" placeholder="请输入设备编号" />
        </el-form-item>

        <el-form-item label="总采收重量(kg)" prop="totalHarvest">
          <el-input-number
            v-model="formData.totalHarvest"
            :min="0"
            :precision="2"
            placeholder="请输入总采收重量"
            style="width: 100%"
          />
        </el-form-item>

        <el-form-item label="平均采收效率(kg/h)" prop="avgHarvestEfficiency">
          <el-input-number
            v-model="formData.avgHarvestEfficiency"
            :min="0"
            :precision="2"
            placeholder="请输入平均采收效率"
            style="width: 100%"
          />
        </el-form-item>

        <el-form-item label="故障次数" prop="faultCount">
          <el-input-number
            v-model="formData.faultCount"
            :min="0"
            placeholder="请输入故障次数"
            style="width: 100%"
          />
        </el-form-item>

        <el-form-item label="采收趋势" prop="harvestTrend">
          <el-select
            v-model="formData.harvestTrend"
            placeholder="请选择采收趋势"
            style="width: 100%"
          >
            <el-option label="上升" :value="1" />
            <el-option label="平稳" :value="2" />
            <el-option label="下降" :value="3" />
          </el-select>
        </el-form-item>

        <el-form-item label="产量区间" prop="yieldInterval">
          <el-select
            v-model="formData.yieldInterval"
            placeholder="请选择产量区间"
            style="width: 100%"
          >
            <el-option label="低产" :value="1" />
            <el-option label="中产" :value="2" />
            <el-option label="高产" :value="3" />
          </el-select>
        </el-form-item>
      </el-form>

      <template #footer>
        <span class="dialog-footer">
          <el-button @click="handleDialogClose">取消</el-button>
          <el-button type="primary" @click="handleSubmit" :loading="submitLoading">
            确定
          </el-button>
        </span>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { Search, Plus, Edit, Delete } from '@element-plus/icons-vue'
import request from '../utils/Request.js'

// 响应式数据
const loading = ref(false)
const submitLoading = ref(false)
const dialogVisible = ref(false)
const isEdit = ref(false)
const tableData = ref([])
const searchFormRef = ref()
const formRef = ref()

// 搜索表单
const searchForm = reactive({
  harvestBatch: '',
  deviceNo: '',
  totalHarvest: '',
  harvestTrend: '',
  yieldInterval: ''
})

// 表单数据
const formData = reactive({
  id: null,
  createTime: '',
  harvestBatch: '',
  deviceNo: '',
  totalHarvest: null,
  avgHarvestEfficiency: null,
  faultCount: null,
  harvestTrend: null,
  yieldInterval: null
})

// 表单验证规则
const formRules = {
  createTime: [{ required: true, message: '请选择日期', trigger: 'change' }],
  harvestBatch: [{ required: true, message: '请输入采收批次', trigger: 'blur' }],
  deviceNo: [{ required: true, message: '请输入设备编号', trigger: 'blur' }],
  totalHarvest: [{ required: true, message: '请输入总采收重量', trigger: 'blur' }],
  avgHarvestEfficiency: [{ required: true, message: '请输入平均采收效率', trigger: 'blur' }],
  faultCount: [{ required: true, message: '请输入故障次数', trigger: 'blur' }],
  harvestTrend: [{ required: true, message: '请选择采收趋势', trigger: 'change' }],
  yieldInterval: [{ required: true, message: '请选择产量区间', trigger: 'change' }]
}

// 分页数据
const pagination = reactive({
  pageNo: 1,
  pageSize: 10,
  totalCount: 0
})

// 获取采收趋势标签类型
const getHarvestTrendTagType = (trend) => {
  const types = { 1: 'success', 2: 'primary', 3: 'danger' }
  return types[trend] || 'info'
}

// 获取采收趋势文本
const getHarvestTrendText = (trend) => {
  const texts = { 1: '上升', 2: '平稳', 3: '下降' }
  return texts[trend] || trend
}

// 获取产量区间标签类型
const getYieldIntervalTagType = (interval) => {
  const types = { 1: 'warning', 2: 'primary', 3: 'success' }
  return types[interval] || 'info'
}

// 获取产量区间文本
const getYieldIntervalText = (interval) => {
  const texts = { 1: '低产', 2: '中产', 3: '高产' }
  return texts[interval] || interval
}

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
      // 将搜索字段映射为模糊查询字段
      harvestBatchFuzzy: searchForm.harvestBatch,
      deviceNoFuzzy: searchForm.deviceNo,
      totalHarvest: searchForm.totalHarvest,
      harvestTrend: searchForm.harvestTrend,
      yieldInterval: searchForm.yieldInterval
    }

    const response = await request({
      url: '/harvestAnalysis/loadDataList',
      params: params
    })

    if (response.code === 200) {
      tableData.value = response.data.list || []
      pagination.totalCount = response.data.totalCount || 0
    } else {
      ElMessage.error(response.info || '加载数据失败')
    }
  } catch (error) {
    console.error('加载数据失败:', error)
    ElMessage.error('加载数据失败')
  } finally {
    loading.value = false
  }
}

// 搜索
const handleSearch = () => {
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
    await ElMessageBox.confirm(`确定要删除序号为 ${row.id} 的数据吗？`, '提示', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    })

    const response = await request({
      url: `/harvestAnalysis/deleteHarvestAnalysisById?id=${row.id}`,
      dataType: 'json'
    })

    if (response.code === 200) {
      ElMessage.success('删除成功')
      loadData()
    } else {
      ElMessage.error(response.info || '删除失败')
    }
  } catch (error) {
    if (error !== 'cancel') {
      console.error('删除失败:', error)
      ElMessage.error('删除失败')
    }
  }
}

// 提交表单
const handleSubmit = async () => {
  if (!formRef.value) return

  try {
    await formRef.value.validate()
    submitLoading.value = true

    let response
    if (isEdit.value) {
      // 编辑
      const { id, ...updateData } = formData
      response = await request({
        url: `/harvestAnalysis/updateHarvestAnalysisById?id=${id}`,
        params: updateData,
        dataType: 'json'
      })
    } else {
      // 新增
      response = await request({
        url: '/harvestAnalysis/add',
        params: formData,
        dataType: 'json'
      })
    }

    if (response.code === 200) {
      ElMessage.success(isEdit.value ? '修改成功' : '新增成功')
      dialogVisible.value = false
      loadData()
    } else {
      ElMessage.error(response.info || (isEdit.value ? '修改失败' : '新增失败'))
    }
  } catch (error) {
    console.error('提交失败:', error)
    ElMessage.error('提交失败')
  } finally {
    submitLoading.value = false
  }
}

// 关闭对话框
const handleDialogClose = () => {
  dialogVisible.value = false
  resetFormData()
  if (formRef.value) {
    formRef.value.clearValidate()
  }
}

// 重置
const handleReset = () => {
  Object.assign(searchForm, {
    harvestBatch: '',
    deviceNo: '',
    harvestTrend:'',
    yieldInterval: ''
  })
  pagination.pageNo = 1
  loadData()
}

// 重置表单数据
const resetFormData = () => {
  Object.assign(formData, {
    id: null,
    createTime: '',
    harvestBatch: '',
    deviceNo: '',
    totalHarvest: null,
    avgHarvestEfficiency: null,
    faultCount: null,
    harvestTrend: null,
    yieldInterval: null
  })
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
</script>

<style scoped>
.harvest-analysis-container {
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

:deep(.el-input-number) {
  width: 100%;
}

:deep(.el-select) {
  width: 100%;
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
