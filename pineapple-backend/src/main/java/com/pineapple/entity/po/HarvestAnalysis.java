package com.pineapple.entity.po;

import com.fasterxml.jackson.annotation.JsonIgnore;
import java.math.BigDecimal;
import java.util.Date;
import com.pineapple.entity.enums.DateTimePatternEnum;
import com.pineapple.utils.DateUtil;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;


/**
 * 
 */
public class HarvestAnalysis implements Serializable {


	/**
	 * 主键ID
	 */
	private Integer id;

	/**
	 * 采收批次
	 */
	private String harvestBatch;

	/**
	 * 设备编号
	 */
	private String deviceNo;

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
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
	@DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private Date createTime;

	/**
	 * 更新时间
	 */
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
	@DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private Date updateTime;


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

	public void setDeviceNo(String deviceNo){
		this.deviceNo = deviceNo;
	}

	public String getDeviceNo(){
		return this.deviceNo;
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

	public void setCreateTime(Date createTime){
		this.createTime = createTime;
	}

	public Date getCreateTime(){
		return this.createTime;
	}

	public void setUpdateTime(Date updateTime){
		this.updateTime = updateTime;
	}

	public Date getUpdateTime(){
		return this.updateTime;
	}

	@Override
	public String toString (){
		return "主键ID:"+(id == null ? "空" : id)+"，采收批次:"+(harvestBatch == null ? "空" : harvestBatch)+"，设备编号:"+(deviceNo == null ? "空" : deviceNo)+"，总采收量kg:"+(totalHarvest == null ? "空" : totalHarvest)+"，平均采收效率:"+(avgHarvestEfficiency == null ? "空" : avgHarvestEfficiency)+"，故障次数:"+(faultCount == null ? "空" : faultCount)+"，采收趋势 1上升 2平稳 3下降:"+(harvestTrend == null ? "空" : harvestTrend)+"，产量区间 1高产 2中产 3低产:"+(yieldInterval == null ? "空" : yieldInterval)+"，创建时间:"+(createTime == null ? "空" : DateUtil.format(createTime, DateTimePatternEnum.YYYY_MM_DD_HH_MM_SS.getPattern()))+"，更新时间:"+(updateTime == null ? "空" : DateUtil.format(updateTime, DateTimePatternEnum.YYYY_MM_DD_HH_MM_SS.getPattern()));
	}
}
