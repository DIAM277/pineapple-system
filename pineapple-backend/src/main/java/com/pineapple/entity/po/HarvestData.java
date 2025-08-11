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
public class HarvestData implements Serializable {


	/**
	 * 主键ID
	 */
	private Integer id;

	/**
	 * 采收日期
	 */
	@JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
	@DateTimeFormat(pattern = "yyyy-MM-dd")
	private Date harvestDate;

	/**
	 * 采收批次
	 */
	private String harvestBatch;

	/**
	 * 设备编号
	 */
	private String deviceNo;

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

	public void setHarvestDate(Date harvestDate){
		this.harvestDate = harvestDate;
	}

	public Date getHarvestDate(){
		return this.harvestDate;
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
		return "主键ID:"+(id == null ? "空" : id)+"，采收日期:"+(harvestDate == null ? "空" : DateUtil.format(harvestDate, DateTimePatternEnum.YYYY_MM_DD.getPattern()))+"，采收批次:"+(harvestBatch == null ? "空" : harvestBatch)+"，设备编号:"+(deviceNo == null ? "空" : deviceNo)+"，采收数量:"+(harvestWeight == null ? "空" : harvestWeight)+"，平均单果重:"+(avgFruitWeight == null ? "空" : avgFruitWeight)+"，采收时长:"+(harvestDuration == null ? "空" : harvestDuration)+"，数据来源 1自动 2手动:"+(dataSource == null ? "空" : dataSource)+"，数据状态 1已上传 2已分析 3已完成:"+(dataStatus == null ? "空" : dataStatus)+"，操作员:"+(operator == null ? "空" : operator)+"，创建时间:"+(createTime == null ? "空" : DateUtil.format(createTime, DateTimePatternEnum.YYYY_MM_DD_HH_MM_SS.getPattern()))+"，更新时间:"+(updateTime == null ? "空" : DateUtil.format(updateTime, DateTimePatternEnum.YYYY_MM_DD_HH_MM_SS.getPattern()));
	}
}
