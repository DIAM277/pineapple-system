<template>
  <div class="harvest-data-container">
    <!-- 页面标题 -->
    <div class="page-header">
      <h2>采收机配置</h2>
    </div>

    <!-- 查询表单 -->
    <el-card class="search-card" shadow="never">
      <el-form :model="searchForm" :inline="true" class="search-form">
        <el-form-item label="采收类型">
          <el-select v-model="searchForm.harvestType" placeholder="请选择采收类型" clearable>
            <el-option label="全部" value="" />
            <el-option label="菠萝全自动采收" value="菠萝全自动采收" />
            <el-option label="菠萝半自动化采收" value="菠萝半自动化采收" />
            <el-option label="菠萝大果专用采收" value="菠萝大果专用采收" />
            <el-option label="菠萝小果专用采收" value="菠萝小果专用采收" />
            <el-option label="菠萝精品果采收" value="菠萝精品果采收" />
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
        <el-table-column prop="configNo" label="配置编号" width="150" />
        <el-table-column prop="harvestType" label="采收类型" min-width="180" />
        <el-table-column prop="conveyorAngle" label="输送链角度" width="120">
          <template #default="{ row }"> {{ row.conveyorAngle }}° </template>
        </el-table-column>
        <el-table-column prop="conveyorSpeed" label="输送链转速 rpm" width="140">
          <template #default="{ row }">
            {{ row.conveyorSpeed }}
          </template>
        </el-table-column>
        <el-table-column prop="flexibleRodSpeed" label="柔性杆转速 rpm" width="140">
          <template #default="{ row }">
            {{ row.flexibleRodSpeed }}
          </template>
        </el-table-column>
        <el-table-column prop="crawlerSpeed" label="履带机前进速度 m/s" min-width="160">
          <template #default="{ row }">
            {{ row.crawlerSpeed }}
          </template>
        </el-table-column>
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
      width="600px"
      :before-close="handleDialogClose"
    >
      <el-form ref="formRef" :model="formData" :rules="formRules" label-width="140px">
        <el-form-item label="配置编号" prop="configNo">
          <el-input v-model="formData.configNo" placeholder="请输入配置编号" :disabled="isEdit" />
        </el-form-item>

        <el-form-item label="采收类型" prop="harvestType">
          <el-select v-model="formData.harvestType" placeholder="请选择采收类型">
            <el-option label="菠萝全自动采收" value="菠萝全自动采收" />
            <el-option label="菠萝半自动化采收" value="菠萝半自动化采收" />
            <el-option label="菠萝大果专用采收" value="菠萝大果专用采收" />
            <el-option label="菠萝小果专用采收" value="菠萝小果专用采收" />
            <el-option label="菠萝精品果采收" value="菠萝精品果采收" />
          </el-select>
        </el-form-item>

        <el-form-item label="输送链角度" prop="conveyorAngle">
          <el-input-number
            v-model="formData.conveyorAngle"
            :min="0"
            :max="90"
            :precision="2"
            placeholder="请输入输送链角度"
          />
          <span class="unit">°</span>
        </el-form-item>

        <el-form-item label="输送链转速" prop="conveyorSpeed">
          <el-input-number
            v-model="formData.conveyorSpeed"
            :min="0"
            :precision="2"
            placeholder="请输入输送链转速"
          />
          <span class="unit">rpm</span>
        </el-form-item>

        <el-form-item label="柔性杆转速" prop="flexibleRodSpeed">
          <el-input-number
            v-model="formData.flexibleRodSpeed"
            :min="0"
            :precision="2"
            placeholder="请输入柔性杆转速"
          />
          <span class="unit">rpm</span>
        </el-form-item>

        <el-form-item label="履带机前进速度" prop="crawlerSpeed">
          <el-input-number
            v-model="formData.crawlerSpeed"
            :min="0"
            :precision="2"
            placeholder="请输入履带机前进速度"
          />
          <span class="unit">m/s</span>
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
import api from '../utils/Api'

// 响应式数据
const loading = ref(false)
const tableData = ref([])
const dialogVisible = ref(false)
const isEdit = ref(false)
const submitLoading = ref(false)
const formRef = ref()

// 搜索表单
const searchForm = reactive({
  harvestType: ''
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
  configNo: '',
  harvestType: '',
  conveyorAngle: null,
  conveyorSpeed: null,
  flexibleRodSpeed: null,
  crawlerSpeed: null
})

// 表单验证规则
const formRules = {
  configNo: [{ required: true, message: '请输入配置编号', trigger: 'blur' }],
  harvestType: [{ required: true, message: '请选择采收类型', trigger: 'change' }],
  conveyorAngle: [{ required: true, message: '请输入输送链角度', trigger: 'blur' }],
  conveyorSpeed: [{ required: true, message: '请输入输送链转速', trigger: 'blur' }],
  flexibleRodSpeed: [{ required: true, message: '请输入柔性杆转速', trigger: 'blur' }],
  crawlerSpeed: [{ required: true, message: '请输入履带机前进速度', trigger: 'blur' }]
}

// 计算属性
const dialogTitle = computed(() => (isEdit.value ? '编辑配置' : '新增配置'))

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
      ...searchForm
    }

    const response = await request({
      url: api.getHarvesterConfigList,
      params: params
    })

    if (response && response.code === 200) {
      tableData.value = response.data.list || []
      pagination.totalCount = response.data.totalCount || 0
    } else {
      ElMessage.error(response?.info || '加载数据失败')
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

// 重置
const handleReset = () => {
  Object.assign(searchForm, {
    harvestType: ''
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
    await ElMessageBox.confirm(`确定要删除配置 "${row.configNo}" 吗？`, '提示', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    })

    const response = await request({
      url: api.deleteHarvesterConfig,
      params: { id: row.id }
    })

    if (response && response.code === 200) {
      ElMessage.success('删除成功')
      loadData()
    } else {
      ElMessage.error(response?.info || '删除失败')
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
        url: `${api.updateHarvesterConfig}?id=${formData.id}`,
        params: updateData,
        dataType: 'json'
      })
    } else {
      // 新增
      response = await request({
        url: api.addHarvesterConfig,
        params: formData,
        dataType: 'json'
      })
    }

    if (response && response.code === 200) {
      ElMessage.success(`${action}成功`)
      handleDialogClose()
      loadData()
    } else {
      ElMessage.error(response?.info || `${action}失败`)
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
    configNo: '',
    harvestType: '',
    conveyorAngle: null,
    conveyorSpeed: null,
    flexibleRodSpeed: null,
    crawlerSpeed: null
  })
}

// 格式化日期时间
const formatDateTime = (dateTime) => {
  if (!dateTime) return ''
  return dateTime.replace('T', ' ').substring(0, 19)
}
</script>

<style scoped>
.harvest-data-container {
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

.unit {
  margin-left: 8px;
  color: #909399;
  font-size: 14px;
}

.dialog-footer {
  display: flex;
  justify-content: flex-end;
  gap: 12px;
}

:deep(.el-input-number) {
  width: 200px;
}

:deep(.el-select) {
  width: 200px;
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
