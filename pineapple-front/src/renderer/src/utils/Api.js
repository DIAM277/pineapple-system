const api = {
  // 用户相关接口
  login: '/account/login',
  logout: '/user/logout',
  getUserInfo: '/user/getUserInfo',
  updateUserInfo: '/user/updateUserInfo',

  // 采收机配置接口
  getHarvesterConfigList: '/harvesterConfig/loadDataList',
  addHarvesterConfig: '/harvesterConfig/add',
  updateHarvesterConfig: '/harvesterConfig/updateHarvesterConfigById',
  deleteHarvesterConfig: '/harvesterConfig/deleteHarvesterConfigById',
  getHarvesterConfigById: '/harvesterConfig/getHarvesterConfigById',
  searchHarvesterConfigByType: '/harvesterConfig/searchByType',

  // 采收数据采集接口
  getHarvestDataList: '/harvestData/loadDataList',
  addHarvestData: '/harvestData/add',
  updateHarvestData: '/harvestData/updateHarvestDataById',
  deleteHarvestData: '/harvestData/deleteHarvestDataById',

  // 采收效果接口
  getHarvestEffectList: '/harvestEffect/loadDataList',
  addHarvestEffect: '/harvestEffect/add',
  updateHarvestEffect: '/harvestEffect/updateHarvestEffectById',
  deleteHarvestEffect: '/harvestEffect/deleteHarvestEffectById',
  getHarvestEffectById: '/harvestEffect/getHarvestEffectById',

  // 设备管理接口
  getDeviceList: '/device/getList',
  getDeviceInfo: '/device/getInfo',
  addDevice: '/device/add',
  updateDevice: '/device/update',
  deleteDevice: '/device/delete',
  getDeviceStatus: '/device/getStatus',

  // 数据分析接口
  getAnalysisData: '/analysis/getData',
  getStatisticsData: '/analysis/getStatistics',
  getChartData: '/analysis/getChartData',

  // 数据导出接口
  exportData: '/export/data',
  getExportHistory: '/export/getHistory',
  downloadExport: '/export/download',
  deleteExport: '/export/delete'
}

export default api
