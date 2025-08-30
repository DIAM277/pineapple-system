<template>
  <div class="harvest-effect-container">
    <!-- 页面标题 -->
    <div class="page-header">
      <h2>采收效果</h2>
    </div>

    <!-- 搜索表单 -->
    <el-card class="search-card" shadow="never">
      <el-form :model="searchForm" :inline="true" class="search-form">
        <el-form-item label="采收类名">
          <el-input
            v-model="searchForm.harvestType"
            placeholder="请输入采收类名"
            clearable
            style="width: 200px"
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
      >
        <el-table-column prop="id" label="序号" width="80" align="center" />
        <el-table-column prop="harvestType" label="采收类名" min-width="120" />
        <el-table-column prop="plantTotal" label="植株总数" width="100" align="center" />
        <el-table-column prop="successFeed" label="成功植株数量" width="120" align="center" />
        <el-table-column prop="pickSuccessRate" label="采摘成功率(%)" width="120" align="center">
          <template #default="{ row }">
            {{ row.pickSuccessRate ? row.pickSuccessRate.toFixed(2) : '0.00' }}
          </template>
        </el-table-column>
        <el-table-column prop="conveyorTotal" label="输送植株总数" width="120" align="center" />
        <el-table-column prop="successConveyor" label="成功输送植株数" width="130" align="center" />
        <el-table-column prop="conveyorSuccessRate" label="输送成功率(%)" width="120" align="center">
          <template #default="{ row }">
            {{ row.conveyorSuccessRate ? row.conveyorSuccessRate.toFixed(2) : '0.00' }}
          </template>
        </el-table-column>
        <el-table-column prop="damageTotal" label="损伤植株数" width="100" align="center" />
        <el-table-column prop="successTransport" label="成功采运植株数" width="130" align="center" />
        <el-table-column prop="harvestDamageRate" label="采损比率(%)" width="120" align="center">
          <template #default="{ row }">
            {{ row.harvestDamageRate ? row.harvestDamageRate.toFixed(2) : '0.00' }}
          </template>
        </el-table-column>
        <el-table-column prop="createTime" label="创建时间" width="160" align="center" />
        <el-table-column label="操作" width="160" align="center" fixed="right">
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
          @size-change="loadData"
          @current-change="loadData"
        />
      </div>
    </el-card>

    <!-- 新增/编辑对话框 -->
    <el-dialog
      v-model="dialogVisible"
      :title="dialogTitle"
      width="600px"
      :close-on-click-modal="false"
      @close="handleDialogClose"
    >
      <el-form
        ref="formRef"
        :model="formData"
        :rules="formRules"
        label-width="120px"
      >
        <el-form-item label="采收类名" prop="harvestType">
          <el-input v-model="formData.harvestType" placeholder="请输入采收类名" />
        </el-form-item>

        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="植株总数" prop="plantTotal">
              <el-input-number
                v-model="formData.plantTotal"
                :min="1"
                placeholder="请输入植株总数"
                style="width: 100%"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="成功植株数量" prop="successFeed">
              <el-input-number
                v-model="formData.successFeed"
                :min="0"
                placeholder="请输入成功植株数量"
                style="width: 100%"
              />
            </el-form-item>
          </el-col>
        </el-row>

        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="输送植株总数" prop="conveyorTotal">
              <el-input-number
                v-model="formData.conveyorTotal"
                :min="1"
                placeholder="请输入输送植株总数"
                style="width: 100%"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="成功输送植株数" prop="successConveyor">
              <el-input-number
                v-model="formData.successConveyor"
                :min="0"
                placeholder="请输入成功输送植株数"
                style="width: 100%"
              />
            </el-form-item>
          </el-col>
        </el-row>

        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="损伤植株数" prop="damageTotal">
              <el-input-number
                v-model="formData.damageTotal"
                :min="0"
                placeholder="请输入损伤植株数"
                style="width: 100%"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="成功采运植株数" prop="successTransport">
              <el-input-number
                v-model="formData.successTransport"
                :min="0"
                placeholder="请输入成功采运植株数"
                style="width: 100%"
              />
            </el-form-item>
          </el-col>
        </el-row>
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
  harvestType: '',
  plantTotal: null,
  successFeed: null,
  conveyorTotal: null,
  successConveyor: null,
  damageTotal: null,
  successTransport: null
})

// 表单验证规则
const formRules = {
  harvestType: [{ required: true, message: '请输入采收类名', trigger: 'blur' }],
  plantTotal: [{ required: true, message: '请输入植株总数', trigger: 'blur' }],
  successFeed: [{ required: true, message: '请输入成功植株数量', trigger: 'blur' }],
  conveyorTotal: [{ required: true, message: '请输入输送植株总数', trigger: 'blur' }],
  successConveyor: [{ required: true, message: '请输入成功输送植株数', trigger: 'blur' }],
  damageTotal: [{ required: true, message: '请输入损伤植株数', trigger: 'blur' }],
  successTransport: [{ required: true, message: '请输入成功采运植株数', trigger: 'blur' }]
}

// 计算属性
const dialogTitle = computed(() => (isEdit.value ? '编辑采收效果' : '新增采收效果'))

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
      harvestTypeFuzzy: searchForm.harvestType
    }

    const response = await request({
      url: '/harvestEffect/loadDataList',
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
  Object.assign(formData, {
    id: row.id,
    harvestType: row.harvestType,
    plantTotal: row.plantTotal,
    successFeed: row.successFeed,
    conveyorTotal: row.conveyorTotal,
    successConveyor: row.successConveyor,
    damageTotal: row.damageTotal,
    successTransport: row.successTransport
  })
  dialogVisible.value = true
}

// 删除
const handleDelete = async (row) => {
  try {
    await ElMessageBox.confirm(`确定要删除采收类名为 "${row.harvestType}" 的记录吗？`, '提示', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    })

    const response = await request({
      url: `/harvestEffect/deleteHarvestEffectById?id=${row.id}`,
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
      // 编辑时，id作为URL参数传递
      response = await request({
        url: `/harvestEffect/updateHarvestEffectById?id=${formData.id}`,
        method: 'POST',
        dataType: 'json',
        params: {
          harvestType: formData.harvestType,
          plantTotal: formData.plantTotal,
          successFeed: formData.successFeed,
          conveyorTotal: formData.conveyorTotal,
          successConveyor: formData.successConveyor,
          damageTotal: formData.damageTotal,
          successTransport: formData.successTransport
        }
      })
    } else {
      // 新增
      response = await request({
        url: '/harvestEffect/add',
        method: 'POST',
        dataType: 'json',
        params: {
          harvestType: formData.harvestType,
          plantTotal: formData.plantTotal,
          successFeed: formData.successFeed,
          conveyorTotal: formData.conveyorTotal,
          successConveyor: formData.successConveyor,
          damageTotal: formData.damageTotal,
          successTransport: formData.successTransport
        }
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

// 重置表单数据
const resetFormData = () => {
  Object.assign(formData, {
    id: null,
    harvestType: '',
    plantTotal: null,
    successFeed: null,
    conveyorTotal: null,
    successConveyor: null,
    damageTotal: null,
    successTransport: null
  })
}
</script>

<style scoped>
.harvest-effect-container {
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

:deep(.el-input-number) {
  width: 100%;
}
</style>

