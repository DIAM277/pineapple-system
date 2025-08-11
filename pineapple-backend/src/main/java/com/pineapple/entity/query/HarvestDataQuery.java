package com.pineapple.entity.query;

import java.math.BigDecimal;
import java.util.Date;


/**
 * 参数
 */
public class HarvestDataQuery extends BaseParam {


	/**
	 * 主键ID
	 */
	private Integer id;

	/**
	 * 采收日期
	 */
	private String harvestDate;

	private String harvestDateStart;

	private String harvestDateEnd;

	/**
	 * 采收批次
	 */
	private String harvestBatch;

	private String harvestBatchFuzzy;

	/**
	 * 设备编号
	 */
	private String deviceNo;

	private String deviceNoFuzzy;

	/**
	 * 采收数量
	 */
	private BigDecimal harvestWeight;

	/**
	 * 平均单果重
	 */
	private Integer avgFruitWeight;

	/**
	 * 采收时长
	 */
	private Integer harvestDuration;

	/**
	 * 数据来源 1自动 2手动
	 */
	private Integer dataSource;

	/**
	 * 数据状态 1已上传 2已分析 3已完成
	 */
	private Integer dataStatus;

	/**
	 * 操作员
	 */
	private String operator;

	private String operatorFuzzy;

	/**
	 * 创建时间
	 */
	private String createTime;

	private String createTimeStart;

	private String createTimeEnd;

	/**
	 * 更新时间
	 */
	private String updateTime;

	private String updateTimeStart;

	private String updateTimeEnd;


	public void setId(Integer id){
		this.id = id;
	}

	public Integer getId(){
		return this.id;
	}

	public void setHarvestDate(String harvestDate){
		this.harvestDate = harvestDate;
	}

	public String getHarvestDate(){
		return this.harvestDate;
	}

	public void setHarvestDateStart(String harvestDateStart){
		this.harvestDateStart = harvestDateStart;
	}

	public String getHarvestDateStart(){
		return this.harvestDateStart;
	}
	public void setHarvestDateEnd(String harvestDateEnd){
		this.harvestDateEnd = harvestDateEnd;
	}

	public String getHarvestDateEnd(){
		return this.harvestDateEnd;
	}

	public void setHarvestBatch(String harvestBatch){
		this.harvestBatch = harvestBatch;
	}

	public String getHarvestBatch(){
		return this.harvestBatch;
	}

	public void setHarvestBatchFuzzy(String harvestBatchFuzzy){
		this.harvestBatchFuzzy = harvestBatchFuzzy;
	}

	public String getHarvestBatchFuzzy(){
		return this.harvestBatchFuzzy;
	}

	public void setDeviceNo(String deviceNo){
		this.deviceNo = deviceNo;
	}

	public String getDeviceNo(){
		return this.deviceNo;
	}

	public void setDeviceNoFuzzy(String deviceNoFuzzy){
		this.deviceNoFuzzy = deviceNoFuzzy;
	}

	public String getDeviceNoFuzzy(){
		return this.deviceNoFuzzy;
	}

	public void setHarvestWeight(BigDecimal harvestWeight){
		this.harvestWeight = harvestWeight;
	}

	public BigDecimal getHarvestWeight(){
		return this.harvestWeight;
	}

	public void setAvgFruitWeight(Integer avgFruitWeight){
		this.avgFruitWeight = avgFruitWeight;
	}

	public Integer getAvgFruitWeight(){
		return this.avgFruitWeight;
	}

	public void setHarvestDuration(Integer harvestDuration){
		this.harvestDuration = harvestDuration;
	}

	public Integer getHarvestDuration(){
		return this.harvestDuration;
	}

	public void setDataSource(Integer dataSource){
		this.dataSource = dataSource;
	}

	public Integer getDataSource(){
		return this.dataSource;
	}

	public void setDataStatus(Integer dataStatus){
		this.dataStatus = dataStatus;
	}

	public Integer getDataStatus(){
		return this.dataStatus;
	}

	public void setOperator(String operator){
		this.operator = operator;
	}

	public String getOperator(){
		return this.operator;
	}

	public void setOperatorFuzzy(String operatorFuzzy){
		this.operatorFuzzy = operatorFuzzy;
	}

	public String getOperatorFuzzy(){
		return this.operatorFuzzy;
	}

	public void setCreateTime(String createTime){
		this.createTime = createTime;
	}

	public String getCreateTime(){
		return this.createTime;
	}

	public void setCreateTimeStart(String createTimeStart){
		this.createTimeStart = createTimeStart;
	}

	public String getCreateTimeStart(){
		return this.createTimeStart;
	}
	public void setCreateTimeEnd(String createTimeEnd){
		this.createTimeEnd = createTimeEnd;
	}

	public String getCreateTimeEnd(){
		return this.createTimeEnd;
	}

	public void setUpdateTime(String updateTime){
		this.updateTime = updateTime;
	}

	public String getUpdateTime(){
		return this.updateTime;
	}

	public void setUpdateTimeStart(String updateTimeStart){
		this.updateTimeStart = updateTimeStart;
	}

	public String getUpdateTimeStart(){
		return this.updateTimeStart;
	}
	public void setUpdateTimeEnd(String updateTimeEnd){
		this.updateTimeEnd = updateTimeEnd;
	}

	public String getUpdateTimeEnd(){
		return this.updateTimeEnd;
	}

}
