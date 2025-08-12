package com.pineapple.entity.query;

import java.math.BigDecimal;
import java.util.Date;


/**
 * 参数
 */
public class HarvestEffectQuery extends BaseParam {


	/**
	 * 主键ID
	 */
	private Integer id;

	/**
	 * 采收类名
	 */
	private String harvestType;

	private String harvestTypeFuzzy;

	/**
	 * 植株总数
	 */
	private Integer plantTotal;

	/**
	 * 成功植株数量
	 */
	private Integer successFeed;

	/**
	 * 采摘成功率
	 */
	private BigDecimal pickSuccessRate;

	/**
	 * 输送植株总数
	 */
	private Integer conveyorTotal;

	/**
	 * 成功输送植株数
	 */
	private Integer successConveyor;

	/**
	 * 输送成功率
	 */
	private BigDecimal conveyorSuccessRate;

	/**
	 * 损伤植株数
	 */
	private Integer damageTotal;

	/**
	 * 成功采运植株数
	 */
	private Integer successTransport;

	/**
	 * 采损比率
	 */
	private BigDecimal harvestDamageRate;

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

	public void setPlantTotal(Integer plantTotal){
		this.plantTotal = plantTotal;
	}

	public Integer getPlantTotal(){
		return this.plantTotal;
	}

	public void setSuccessFeed(Integer successFeed){
		this.successFeed = successFeed;
	}

	public Integer getSuccessFeed(){
		return this.successFeed;
	}

	public void setPickSuccessRate(BigDecimal pickSuccessRate){
		this.pickSuccessRate = pickSuccessRate;
	}

	public BigDecimal getPickSuccessRate(){
		return this.pickSuccessRate;
	}

	public void setConveyorTotal(Integer conveyorTotal){
		this.conveyorTotal = conveyorTotal;
	}

	public Integer getConveyorTotal(){
		return this.conveyorTotal;
	}

	public void setSuccessConveyor(Integer successConveyor){
		this.successConveyor = successConveyor;
	}

	public Integer getSuccessConveyor(){
		return this.successConveyor;
	}

	public void setConveyorSuccessRate(BigDecimal conveyorSuccessRate){
		this.conveyorSuccessRate = conveyorSuccessRate;
	}

	public BigDecimal getConveyorSuccessRate(){
		return this.conveyorSuccessRate;
	}

	public void setDamageTotal(Integer damageTotal){
		this.damageTotal = damageTotal;
	}

	public Integer getDamageTotal(){
		return this.damageTotal;
	}

	public void setSuccessTransport(Integer successTransport){
		this.successTransport = successTransport;
	}

	public Integer getSuccessTransport(){
		return this.successTransport;
	}

	public void setHarvestDamageRate(BigDecimal harvestDamageRate){
		this.harvestDamageRate = harvestDamageRate;
	}

	public BigDecimal getHarvestDamageRate(){
		return this.harvestDamageRate;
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
