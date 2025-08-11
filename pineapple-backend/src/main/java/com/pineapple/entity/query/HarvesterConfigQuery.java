package com.pineapple.entity.query;

import java.math.BigDecimal;
import java.util.Date;


/**
 * 参数
 */
public class HarvesterConfigQuery extends BaseParam {


	/**
	 * 主键ID
	 */
	private Integer id;

	/**
	 * 配置编号
	 */
	private String configNo;

	private String configNoFuzzy;

	/**
	 * 采收类名
	 */
	private String harvestType;

	private String harvestTypeFuzzy;

	/**
	 * 输送链角度
	 */
	private BigDecimal conveyorAngle;

	/**
	 * 输送链转速
	 */
	private BigDecimal conveyorSpeed;

	/**
	 * 柔性杆转速
	 */
	private BigDecimal flexibleRodSpeed;

	/**
	 * 履带机前进速度
	 */
	private BigDecimal crawlerSpeed;

	/**
	 * 创建时间
	 */
	private String createTime;

	private String createTimeStart;

	private String createTimeEnd;

	/**
	 * 修改时间
	 */
	private String updateTime;

	private String updateTimeStart;

	private String updateTimeEnd;

	/**
	 * 1正常 0删除
	 */
	private Integer isDeleted;


	public void setId(Integer id){
		this.id = id;
	}

	public Integer getId(){
		return this.id;
	}

	public void setConfigNo(String configNo){
		this.configNo = configNo;
	}

	public String getConfigNo(){
		return this.configNo;
	}

	public void setConfigNoFuzzy(String configNoFuzzy){
		this.configNoFuzzy = configNoFuzzy;
	}

	public String getConfigNoFuzzy(){
		return this.configNoFuzzy;
	}

	public void setHarvestType(String harvestType){
		this.harvestType = harvestType;
	}

	public String getHarvestType(){
		return this.harvestType;
	}

	public void setHarvestTypeFuzzy(String harvestTypeFuzzy){
		this.harvestTypeFuzzy = harvestTypeFuzzy;
	}

	public String getHarvestTypeFuzzy(){
		return this.harvestTypeFuzzy;
	}

	public void setConveyorAngle(BigDecimal conveyorAngle){
		this.conveyorAngle = conveyorAngle;
	}

	public BigDecimal getConveyorAngle(){
		return this.conveyorAngle;
	}

	public void setConveyorSpeed(BigDecimal conveyorSpeed){
		this.conveyorSpeed = conveyorSpeed;
	}

	public BigDecimal getConveyorSpeed(){
		return this.conveyorSpeed;
	}

	public void setFlexibleRodSpeed(BigDecimal flexibleRodSpeed){
		this.flexibleRodSpeed = flexibleRodSpeed;
	}

	public BigDecimal getFlexibleRodSpeed(){
		return this.flexibleRodSpeed;
	}

	public void setCrawlerSpeed(BigDecimal crawlerSpeed){
		this.crawlerSpeed = crawlerSpeed;
	}

	public BigDecimal getCrawlerSpeed(){
		return this.crawlerSpeed;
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

	public void setIsDeleted(Integer isDeleted){
		this.isDeleted = isDeleted;
	}

	public Integer getIsDeleted(){
		return this.isDeleted;
	}

}
