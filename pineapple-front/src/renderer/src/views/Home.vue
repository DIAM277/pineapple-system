<template>
  <div class="harvest-analysis-container">
    <!-- 页面标题 -->

    <!-- 统计卡片 -->
    <el-row :gutter="20" class="stats-row">
      <el-col :span="6">
        <el-card class="stats-card" shadow="hover">
          <div class="stats-content">
            <div class="stats-icon total">
              <el-icon size="24"><DataAnalysis /></el-icon>
            </div>
            <div class="stats-info">
              <div class="stats-value">{{ totalStats.totalWeight }}</div>
              <div class="stats-label">总采收重量(kg)</div>
            </div>
          </div>
        </el-card>
      </el-col>

      <el-col :span="6">
        <el-card class="stats-card" shadow="hover">
          <div class="stats-content">
            <div class="stats-icon count">
              <el-icon size="24"><Box /></el-icon>
            </div>
            <div class="stats-info">
              <div class="stats-value">{{ totalStats.totalCount }}</div>
              <div class="stats-label">总采收数量(个)</div>
            </div>
          </div>
        </el-card>
      </el-col>

      <el-col :span="6">
        <el-card class="stats-card" shadow="hover">
          <div class="stats-content">
            <div class="stats-icon efficiency">
              <el-icon size="24"><Timer /></el-icon>
            </div>
            <div class="stats-info">
              <div class="stats-value">{{ totalStats.avgEfficiency }}</div>
              <div class="stats-label">平均效率(个/小时)</div>
            </div>
          </div>
        </el-card>
      </el-col>

      <el-col :span="6">
        <el-card class="stats-card" shadow="hover">
          <div class="stats-content">
            <div class="stats-icon device">
              <el-icon size="24"><Monitor /></el-icon>
            </div>
            <div class="stats-info">
              <div class="stats-value">{{ totalStats.deviceCount }}</div>
              <div class="stats-label">设备数量(台)</div>
            </div>
          </div>
        </el-card>
      </el-col>
    </el-row>

    <!-- 图表区域 -->
    <el-row :gutter="20" class="charts-row">
      <!-- 采收趋势图 -->
      <el-col :span="12">
        <el-card class="chart-card" shadow="never">
          <template #header>
            <div class="card-header">
              <span>采收趋势分析</span>
              <el-date-picker
                v-model="trendDateRange"
                type="daterange"
                range-separator="至"
                start-placeholder="开始日期"
                end-placeholder="结束日期"
                format="YYYY-MM-DD"
                value-format="YYYY-MM-DD"
                size="small"
                @change="updateTrendChart"
              />
            </div>
          </template>
          <div ref="trendChartRef" class="chart-container"></div>
        </el-card>
      </el-col>

      <!-- 故障统计图 -->
      <el-col :span="12">
        <el-card class="chart-card" shadow="never">
          <template #header>
            <div class="card-header">
              <span>设备故障统计</span>
            </div>
          </template>
          <div ref="faultChartRef" class="chart-container"></div>
        </el-card>
      </el-col>
    </el-row>

    <el-row :gutter="20" class="charts-row">
      <!-- 设备效率对比 -->
      <el-col :span="12">
        <el-card class="chart-card" shadow="never">
          <template #header>
            <div class="card-header">
              <span>设备效率对比</span>
            </div>
          </template>
          <div ref="deviceChartRef" class="chart-container"></div>
        </el-card>
      </el-col>

      <!-- 月度统计 -->
      <el-col :span="12">
        <el-card class="chart-card" shadow="never">
          <template #header>
            <div class="card-header">
              <span>月度采收统计</span>
              <el-select v-model="selectedYear" size="small" @change="updateMonthlyChart">
                <el-option label="2024年" value="2024" />
                <el-option label="2023年" value="2023" />
              </el-select>
            </div>
          </template>
          <div ref="monthlyChartRef" class="chart-container"></div>
        </el-card>
      </el-col>
    </el-row>

    <!-- 详细数据表格 -->
    <el-card class="table-card" shadow="never">
      <template #header>
        <div class="card-header">
          <span>详细数据</span>
          <div>
            <el-button type="primary" size="small" @click="exportData" :icon="Download"
              >导出数据</el-button
            >
          </div>
        </div>
      </template>

      <el-table
        :data="analysisData"
        v-loading="loading"
        stripe
        border
        style="width: 100%"
        :header-cell-style="{ background: '#f5f7fa', color: '#606266' }"
      >
        <el-table-column prop="date" label="日期" width="120" />
        <el-table-column prop="deviceNo" label="设备编号" width="120" />
        <el-table-column prop="totalWeight" label="重量(kg)" width="120">
          <template #default="{ row }">
            {{ row.totalWeight?.toFixed(2) }}
          </template>
        </el-table-column>
        <el-table-column prop="totalCount" label="数量(个)" width="120" />
        <el-table-column prop="efficiency" label="效率(个/小时)" min-width="140">
          <template #default="{ row }">
            {{ row.efficiency?.toFixed(1) }}
          </template>
        </el-table-column>
        <el-table-column prop="qualityRate" label="优质率(%)" width="120">
          <template #default="{ row }"> {{ row.qualityRate?.toFixed(1) }}% </template>
        </el-table-column>
        <el-table-column prop="workingHours" label="工作时长(小时)" min-width="140">
          <template #default="{ row }">
            {{ (row.workingHours / 60)?.toFixed(1) }}
          </template>
        </el-table-column>
        <el-table-column prop="operator" label="操作员" min-width="100" />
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
  </div>
</template>

<script setup>
import { ref, reactive, onMounted, nextTick, onBeforeUnmount } from 'vue'
import { ElMessage } from 'element-plus'
import { DataAnalysis, Box, Timer, Monitor, Download } from '@element-plus/icons-vue'
import * as echarts from 'echarts'
import request from '../utils/Request.js'

// 响应式数据
const loading = ref(false)
const analysisData = ref([])
const trendDateRange = ref(['2024-08-01', '2024-08-31'])
const selectedYear = ref('2024')

// 图表引用
const trendChartRef = ref(null)
const faultChartRef = ref(null)
const deviceChartRef = ref(null)
const monthlyChartRef = ref(null)

// 图表实例
let trendChart = null
let faultChart = null
let deviceChart = null
let monthlyChart = null

// 统计数据
const totalStats = reactive({
  totalWeight: '12,580.5',
  totalCount: '15,200',
  avgEfficiency: '85.6',
  deviceCount: '8'
})

// 分页数据
const pagination = reactive({
  pageNo: 1,
  pageSize: 10,
  totalCount: 0
})

// 计算统计数据
const calculateStatistics = (analysisData, harvestData, effectData) => {
  // 计算总采收重量
  const totalWeight = harvestData.reduce((sum, item) => {
    return sum + (parseFloat(item.harvestWeight) || 0)
  }, 0)

  // 计算总采收数量（基于平均单果重估算）
  const totalCount = harvestData.reduce((sum, item) => {
    const weight = parseFloat(item.harvestWeight) || 0
    const avgWeight = parseFloat(item.avgFruitWeight) || 200 // 默认200g
    return sum + Math.round((weight * 1000) / avgWeight) // 转换为个数
  }, 0)

  // 计算平均效率
  const avgEfficiency =
    analysisData.length > 0
      ? analysisData.reduce((sum, item) => sum + (parseFloat(item.avgHarvestEfficiency) || 0), 0) /
        analysisData.length
      : 0

  // 计算设备数量（基于分析数据中的唯一设备编号）
  const deviceCount = new Set(analysisData.map(item => item.deviceNo).filter(Boolean)).size

  // 更新统计数据
  totalStats.totalWeight = totalWeight.toLocaleString('zh-CN', { maximumFractionDigits: 1 })
  totalStats.totalCount = totalCount.toLocaleString('zh-CN')
  totalStats.avgEfficiency = avgEfficiency.toFixed(1)
  totalStats.deviceCount = deviceCount.toString()
}

// 页面加载时初始化
onMounted(() => {
  loadStatisticsData()
  loadAnalysisData()
  nextTick(() => {
    initCharts()
  })
})

// 加载统计数据
const loadStatisticsData = async () => {
  try {
    // 获取采收分析数据
    const analysisResponse = await request({
      url: '/harvestAnalysis/loadDataList',
      method: 'post',
      data: { pageNum: 1, pageSize: 100 }
    })

    // 获取采收数据
    const harvestResponse = await request({
      url: '/harvestData/loadDataList',
      method: 'post',
      data: { pageNum: 1, pageSize: 100 }
    })

    // 获取采收效果数据
    const effectResponse = await request({
      url: '/harvestEffect/loadDataList',
      method: 'post',
      data: { pageNum: 1, pageSize: 100 }
    })

    const analysisData = analysisResponse.data?.list || []
    const harvestData = harvestResponse.data?.list || []
    const effectData = effectResponse.data?.list || []

    // 计算统计数据
    calculateStatistics(analysisData, harvestData, effectData)

    // 更新图表数据
    setTimeout(() => {
      updateChartsWithRealData(analysisData, harvestData, effectData)
    }, 100)

  } catch (error) {
    console.error('加载统计数据失败:', error)
    ElMessage.error('加载统计数据失败')
  }
}

// 加载分析数据
const loadAnalysisData = async () => {
  loading.value = true
  try {
    const response = await request({
      url: '/harvestAnalysis/loadDataList',
      method: 'GET',
      params: {
        pageNo: pagination.pageNo,
        pageSize: pagination.pageSize
      }
    })

    if (response.code === 200) {
      analysisData.value = response.data?.list || []
      pagination.totalCount = response.data?.totalCount || 0
    }
  } catch (error) {
    console.error('加载数据失败:', error)
    ElMessage.error('加载数据失败')
  } finally {
    loading.value = false
  }
}

// 初始化图表
const initCharts = () => {
  initTrendChart()
  initFaultChart()
  initDeviceChart()
  initMonthlyChart()
}

// 基于真实数据更新图表
const updateChartsWithRealData = (analysisData, harvestData, effectData) => {
  updateTrendChartWithData(harvestData)
  updateFaultChartWithData(analysisData)
  updateDeviceChartWithData(analysisData)
  updateMonthlyChartWithData(harvestData)
}

// 更新趋势图（基于真实数据）
const updateTrendChartWithData = (harvestData) => {
  if (!trendChart || !harvestData.length) return

  // 按日期分组统计
  const dateMap = new Map()
  harvestData.forEach((item) => {
    const date = new Date(item.harvestDate).toLocaleDateString('zh-CN', {
      month: '2-digit',
      day: '2-digit'
    })
    if (!dateMap.has(date)) {
      dateMap.set(date, { weight: 0, count: 0 })
    }
    const data = dateMap.get(date)
    data.weight += parseFloat(item.harvestWeight) || 0
    const avgWeight = parseFloat(item.avgFruitWeight) || 200
    data.count += Math.round(((parseFloat(item.harvestWeight) || 0) * 1000) / avgWeight)
  })

  const dates = Array.from(dateMap.keys()).sort()
  const weights = dates.map((date) => dateMap.get(date).weight)
  const counts = dates.map((date) => dateMap.get(date).count)

  const option = {
    tooltip: {
      trigger: 'axis',
      axisPointer: { type: 'cross' }
    },
    legend: { data: ['重量', '数量'] },
    xAxis: {
      type: 'category',
      data: dates
    },
    yAxis: [
      { type: 'value', name: '重量(kg)', position: 'left' },
      { type: 'value', name: '数量(个)', position: 'right' }
    ],
    series: [
      {
        name: '重量',
        type: 'line',
        yAxisIndex: 0,
        data: weights,
        smooth: true,
        itemStyle: { color: '#409EFF' }
      },
      {
        name: '数量',
        type: 'line',
        yAxisIndex: 1,
        data: counts,
        smooth: true,
        itemStyle: { color: '#67C23A' }
      }
    ]
  }
  trendChart.setOption(option)
}

// 初始化趋势图
const initTrendChart = () => {
  if (!trendChartRef.value) return
  trendChart = echarts.init(trendChartRef.value)
  // 初始化空图表，等待真实数据
  const option = {
    tooltip: { trigger: 'axis', axisPointer: { type: 'cross' } },
    legend: { data: ['重量', '数量'] },
    xAxis: { type: 'category', data: [] },
    yAxis: [
      { type: 'value', name: '重量(kg)', position: 'left' },
      { type: 'value', name: '数量(个)', position: 'right' }
    ],
    series: [
      {
        name: '重量',
        type: 'line',
        yAxisIndex: 0,
        data: [],
        smooth: true,
        itemStyle: { color: '#409EFF' }
      },
      {
        name: '数量',
        type: 'line',
        yAxisIndex: 1,
        data: [],
        smooth: true,
        itemStyle: { color: '#67C23A' }
      }
    ]
  }
  trendChart.setOption(option)
}

// 更新故障统计图（基于真实数据）
const updateFaultChartWithData = (analysisData) => {
  if (!faultChart || !analysisData.length) return

  // 按设备统计故障次数
  const deviceFaultMap = new Map()
  analysisData.forEach((item) => {
    const deviceNo = item.deviceNo || '未知设备'
    const faultCount = parseInt(item.faultCount) || 0
    if (!deviceFaultMap.has(deviceNo)) {
      deviceFaultMap.set(deviceNo, 0)
    }
    deviceFaultMap.set(deviceNo, deviceFaultMap.get(deviceNo) + faultCount)
  })

  const devices = Array.from(deviceFaultMap.keys())
  const faultCounts = devices.map((device) => deviceFaultMap.get(device))

  const option = {
    tooltip: {
      trigger: 'axis',
      axisPointer: { type: 'shadow' }
    },
    xAxis: {
      type: 'category',
      data: devices
    },
    yAxis: {
      type: 'value',
      name: '故障次数'
    },
    series: [
      {
        name: '故障次数',
        type: 'bar',
        data: faultCounts,
        itemStyle: {
          color: new echarts.graphic.LinearGradient(0, 0, 0, 1, [
            { offset: 0, color: '#ff6b6b' },
            { offset: 0.5, color: '#ee5a24' },
            { offset: 1, color: '#e55039' }
          ])
        }
      }
    ]
  }
  faultChart.setOption(option)
}

// 初始化故障统计图
const initFaultChart = () => {
  if (!faultChartRef.value) return
  faultChart = echarts.init(faultChartRef.value)
  // 初始化空图表
  const option = {
    tooltip: { trigger: 'axis', axisPointer: { type: 'shadow' } },
    xAxis: { type: 'category', data: [] },
    yAxis: { type: 'value', name: '故障次数' },
    series: [{
      name: '故障次数',
      type: 'bar',
      data: [],
      itemStyle: {
        color: new echarts.graphic.LinearGradient(0, 0, 0, 1, [
          { offset: 0, color: '#ff6b6b' },
          { offset: 0.5, color: '#ee5a24' },
          { offset: 1, color: '#e55039' }
        ])
      }
    }]
  }
  faultChart.setOption(option)
}

// 更新设备效率图（基于真实数据）
const updateDeviceChartWithData = (analysisData) => {
  if (!deviceChart || !analysisData.length) return

  // 按设备统计效率
  const deviceMap = new Map()
  analysisData.forEach((item) => {
    const deviceNo = item.deviceNo || '未知设备'
    const efficiency = parseFloat(item.avgHarvestEfficiency) || 0
    if (!deviceMap.has(deviceNo)) {
      deviceMap.set(deviceNo, { totalEfficiency: 0, count: 0 })
    }
    const data = deviceMap.get(deviceNo)
    data.totalEfficiency += efficiency
    data.count++
  })

  const devices = Array.from(deviceMap.keys())
  const efficiencies = devices.map((device) => {
    const data = deviceMap.get(device)
    return Math.round(data.totalEfficiency / data.count)
  })

  const option = {
    tooltip: {
      trigger: 'axis',
      axisPointer: { type: 'shadow' }
    },
    xAxis: {
      type: 'category',
      data: devices
    },
    yAxis: {
      type: 'value',
      name: '效率(个/小时)'
    },
    series: [
      {
        name: '效率',
        type: 'bar',
        data: efficiencies,
        itemStyle: {
          color: new echarts.graphic.LinearGradient(0, 0, 0, 1, [
            { offset: 0, color: '#409EFF' },
            { offset: 1, color: '#67C23A' }
          ])
        }
      }
    ]
  }
  deviceChart.setOption(option)
}

// 初始化设备效率图
const initDeviceChart = () => {
  if (!deviceChartRef.value) return
  deviceChart = echarts.init(deviceChartRef.value)
  // 初始化空图表
  const option = {
    tooltip: { trigger: 'axis', axisPointer: { type: 'shadow' } },
    xAxis: { type: 'category', data: [] },
    yAxis: { type: 'value', name: '效率(个/小时)' },
    series: [
      {
        name: '效率',
        type: 'bar',
        data: [],
        itemStyle: {
          color: new echarts.graphic.LinearGradient(0, 0, 0, 1, [
            { offset: 0, color: '#409EFF' },
            { offset: 1, color: '#67C23A' }
          ])
        }
      }
    ]
  }
  deviceChart.setOption(option)
}

// 更新月度统计图（基于真实数据）
const updateMonthlyChartWithData = (harvestData) => {
  if (!monthlyChart || !harvestData.length) return

  // 按月份统计采收量
  const monthlyStats = new Array(12).fill(0)
  harvestData.forEach((item) => {
    const date = new Date(item.harvestDate)
    const month = date.getMonth()
    monthlyStats[month] += parseFloat(item.harvestWeight) || 0
  })

  const option = {
    tooltip: { trigger: 'axis' },
    xAxis: {
      type: 'category',
      data: ['1月', '2月', '3月', '4月', '5月', '6月', '7月', '8月', '9月', '10月', '11月', '12月']
    },
    yAxis: {
      type: 'value',
      name: '重量(kg)'
    },
    series: [
      {
        name: '月度采收量',
        type: 'bar',
        data: monthlyStats,
        itemStyle: { color: '#409EFF' }
      }
    ]
  }
  monthlyChart.setOption(option)
}

// 初始化月度统计图
const initMonthlyChart = () => {
  if (!monthlyChartRef.value) return
  monthlyChart = echarts.init(monthlyChartRef.value)
  // 初始化空图表
  const option = {
    tooltip: { trigger: 'axis' },
    xAxis: {
      type: 'category',
      data: ['1月', '2月', '3月', '4月', '5月', '6月', '7月', '8月', '9月', '10月', '11月', '12月']
    },
    yAxis: {
      type: 'value',
      name: '重量(kg)'
    },
    series: [
      {
        name: '月度采收量',
        type: 'bar',
        data: new Array(12).fill(0),
        itemStyle: { color: '#409EFF' }
      }
    ]
  }
  monthlyChart.setOption(option)
}

// 更新趋势图
const updateTrendChart = () => {
  if (trendChart) {
    // 根据日期范围更新数据
    initTrendChart()
  }
}

// 更新月度图表
const updateMonthlyChart = () => {
  if (monthlyChart) {
    // 根据年份更新数据
    initMonthlyChart()
  }
}

// 导出数据
const exportData = () => {
  ElMessage.success('数据导出功能开发中...')
}

// 分页大小改变
const handleSizeChange = (size) => {
  pagination.pageSize = size
  pagination.pageNo = 1
  loadAnalysisData()
}

// 当前页改变
const handleCurrentChange = (page) => {
  pagination.pageNo = page
  loadAnalysisData()
}

// 窗口大小改变时重新调整图表
window.addEventListener('resize', () => {
  if (trendChart) trendChart.resize()
  if (faultChart) faultChart.resize()
  if (deviceChart) deviceChart.resize()
  if (monthlyChart) monthlyChart.resize()
})

// 组件卸载时销毁图表
onBeforeUnmount(() => {
  if (trendChart) {
    trendChart.dispose()
    trendChart = null
  }
  if (faultChart) {
    faultChart.dispose()
    faultChart = null
  }
  if (deviceChart) {
    deviceChart.dispose()
    deviceChart = null
  }
  if (monthlyChart) {
    monthlyChart.dispose()
    monthlyChart = null
  }
})
</script>

<style scoped>
.harvest-analysis-container {
  height: 100%;
  display: flex;
  flex-direction: column;
  padding: 24px;
  background: linear-gradient(135deg, #f5f7fa 0%, #c3cfe2 100%);
  min-height: calc(100vh - 60px);
}

.page-header {
  margin-bottom: 20px;
}

.page-header h2 {
  margin: 0;
  color: #303133;
  font-size: 24px;
  font-weight: 700;
  text-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
}

.stats-row {
  margin-bottom: 24px;
}

.stats-card {
  border-radius: 12px;
  transition: all 0.3s cubic-bezier(0.4, 0, 0.2, 1);
  border: 1px solid rgba(255, 255, 255, 0.2);
  background: rgba(255, 255, 255, 0.95);
  backdrop-filter: blur(10px);
  box-shadow: 0 4px 20px rgba(0, 0, 0, 0.08);
}

.stats-card:hover {
  transform: translateY(-4px);
  box-shadow: 0 8px 30px rgba(0, 0, 0, 0.12);
}

.stats-content {
  display: flex;
  align-items: center;
  padding: 16px 0;
}

.stats-icon {
  width: 70px;
  height: 70px;
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  margin-right: 20px;
  color: white;
  box-shadow: 0 4px 15px rgba(0, 0, 0, 0.2);
}

.stats-icon.total {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
}

.stats-icon.count {
  background: linear-gradient(135deg, #f093fb 0%, #f5576c 100%);
}

.stats-icon.efficiency {
  background: linear-gradient(135deg, #4facfe 0%, #00f2fe 100%);
}

.stats-icon.device {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
}

.stats-info {
  flex: 1;
}

.stats-value {
  font-size: 28px;
  font-weight: 700;
  background: linear-gradient(135deg, #409EFF, #67C23A);
  -webkit-background-clip: text;
  -webkit-text-fill-color: transparent;
  background-clip: text;
  margin-bottom: 6px;
  text-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
}

.stats-label {
  font-size: 15px;
  color: #606266;
  font-weight: 500;
  letter-spacing: 0.5px;
}

.charts-row {
  margin-bottom: 24px;
}

.chart-card {
  height: 420px;
  border-radius: 12px;
  border: 1px solid rgba(255, 255, 255, 0.2);
  background: rgba(255, 255, 255, 0.95);
  backdrop-filter: blur(10px);
  box-shadow: 0 4px 20px rgba(0, 0, 0, 0.08);
  transition: all 0.3s cubic-bezier(0.4, 0, 0.2, 1);
}

.chart-card:hover {
  transform: translateY(-2px);
  box-shadow: 0 8px 30px rgba(0, 0, 0, 0.12);
}

.chart-card :deep(.el-card__header) {
  background: linear-gradient(135deg, #fafbfc, #f1f3f4);
  border-bottom: 1px solid #e4e7ed;
  border-radius: 12px 12px 0 0;
  padding: 20px 24px;
  font-size: 16px;
}

.chart-card :deep(.el-card__body) {
  height: calc(100% - 80px);
  padding: 24px;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  font-weight: 600;
  color: #303133;
}

.chart-container {
  width: 100%;
  height: 100%;
  border-radius: 8px;
}

.table-card {
  flex: 1;
  display: flex;
  flex-direction: column;
  min-height: 0;
  border-radius: 12px;
  border: 1px solid rgba(255, 255, 255, 0.2);
  background: rgba(255, 255, 255, 0.95);
  backdrop-filter: blur(10px);
  box-shadow: 0 4px 20px rgba(0, 0, 0, 0.08);
}

.table-card :deep(.el-card__header) {
  background: linear-gradient(135deg, #fafbfc, #f1f3f4);
  border-bottom: 1px solid #e4e7ed;
  border-radius: 12px 12px 0 0;
  padding: 20px 24px;
  font-size: 16px;
}

.table-card :deep(.el-card__body) {
  flex: 1;
  display: flex;
  flex-direction: column;
  padding: 24px;
  min-height: 0;
  overflow: hidden;
}

.table-card :deep(.el-table) {
  flex: 1;
  overflow: auto;
  border-radius: 8px;
}

.pagination-container {
  margin-top: 20px;
  display: flex;
  justify-content: flex-end;
}

/* 响应式设计 */
@media (max-width: 1200px) {
  .harvest-analysis-container {
    padding: 20px;
  }
  
  .stats-value {
    font-size: 24px;
  }
  
  .stats-icon {
    width: 60px;
    height: 60px;
  }
}

@media (max-width: 768px) {
  .harvest-analysis-container {
    padding: 16px;
  }
  
  .stats-value {
    font-size: 20px;
  }
  
  .stats-icon {
    width: 50px;
    height: 50px;
    margin-right: 12px;
  }
  
  .chart-card {
    height: 350px;
  }
  
  .chart-card :deep(.el-card__header) {
    padding: 16px 20px;
    font-size: 15px;
  }
  
  .chart-card :deep(.el-card__body) {
    padding: 20px;
  }
  
  .table-card :deep(.el-card__header) {
    padding: 16px 20px;
    font-size: 15px;
  }
  
  .table-card :deep(.el-card__body) {
    padding: 20px;
  }
}

@media (max-width: 480px) {
  .stats-content {
    flex-direction: column;
    text-align: center;
    padding: 12px 0;
  }
  
  .stats-icon {
    margin-right: 0;
    margin-bottom: 8px;
  }
  
  .chart-card {
    height: 300px;
  }
}

/* 加载动画 */
@keyframes fadeInUp {
  from {
    opacity: 0;
    transform: translateY(30px);
  }
  to {
    opacity: 1;
    transform: translateY(0);
  }
}

.stats-card, .chart-card, .table-card {
  animation: fadeInUp 0.6s ease-out;
}

.stats-card:nth-child(1) { animation-delay: 0.1s; }
.stats-card:nth-child(2) { animation-delay: 0.2s; }
.stats-card:nth-child(3) { animation-delay: 0.3s; }
.stats-card:nth-child(4) { animation-delay: 0.4s; }

.chart-card:nth-child(1) { animation-delay: 0.5s; }
.chart-card:nth-child(2) { animation-delay: 0.6s; }

.table-card { animation-delay: 0.7s; }
</style>
