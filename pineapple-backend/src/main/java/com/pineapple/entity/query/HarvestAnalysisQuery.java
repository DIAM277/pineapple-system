package com.pineapple.entity.query;

import java.math.BigDecimal;
import java.util.Date;


/**
 * 参数
 */
public class HarvestAnalysisQuery extends BaseParam {


	/**
	 * 主键ID
	 */
	private Integer id;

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
	 * 总采收量kg
	 */
	private BigDecimal totalHarvest;

	/**
	 * 平均采收效率
	 */
	private BigDecimal avgHarvestEfficiency;

	/**
	 * 故障次数
	 */
	private Integer faultCount;

	/**
	 * 采收趋势 1上升 2平稳 3下降
	 */
	private Integer harvestTrend;

	/**
	 * 产量区间 1高产 2中产 3低产
	 */
	private Integer yieldInterval;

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

	public void setTotalHarvest(BigDecimal totalHarvest){
		this.totalHarvest = totalHarvest;
	}

	public BigDecimal getTotalHarvest(){
		return this.totalHarvest;
	}

	public void setAvgHarvestEfficiency(BigDecimal avgHarvestEfficiency){
		this.avgHarvestEfficiency = avgHarvestEfficiency;
	}

	public BigDecimal getAvgHarvestEfficiency(){
		return this.avgHarvestEfficiency;
	}

	public void setFaultCount(Integer faultCount){
		this.faultCount = faultCount;
	}

	public Integer getFaultCount(){
		return this.faultCount;
	}

	public void setHarvestTrend(Integer harvestTrend){
		this.harvestTrend = harvestTrend;
	}

	public Integer getHarvestTrend(){
		return this.harvestTrend;
	}

	public void setYieldInterval(Integer yieldInterval){
		this.yieldInterval = yieldInterval;
	}

	public Integer getYieldInterval(){
		return this.yieldInterval;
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
