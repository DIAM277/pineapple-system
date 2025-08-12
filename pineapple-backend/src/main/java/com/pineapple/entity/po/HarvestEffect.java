package com.pineapple.entity.po;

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
public class HarvestEffect implements Serializable {


	/**
	 * 主键ID
	 */
	private Integer id;

	/**
	 * 采收类名
	 */
	private String harvestType;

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

	public void setHarvestType(String harvestType){
		this.harvestType = harvestType;
	}

	public String getHarvestType(){
		return this.harvestType;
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
		return "主键ID:"+(id == null ? "空" : id)+"，采收类名:"+(harvestType == null ? "空" : harvestType)+"，植株总数:"+(plantTotal == null ? "空" : plantTotal)+"，成功植株数量:"+(successFeed == null ? "空" : successFeed)+"，采摘成功率:"+(pickSuccessRate == null ? "空" : pickSuccessRate)+"，输送植株总数:"+(conveyorTotal == null ? "空" : conveyorTotal)+"，成功输送植株数:"+(successConveyor == null ? "空" : successConveyor)+"，输送成功率:"+(conveyorSuccessRate == null ? "空" : conveyorSuccessRate)+"，损伤植株数:"+(damageTotal == null ? "空" : damageTotal)+"，成功采运植株数:"+(successTransport == null ? "空" : successTransport)+"，采损比率:"+(harvestDamageRate == null ? "空" : harvestDamageRate)+"，创建时间:"+(createTime == null ? "空" : DateUtil.format(createTime, DateTimePatternEnum.YYYY_MM_DD_HH_MM_SS.getPattern()))+"，更新时间:"+(updateTime == null ? "空" : DateUtil.format(updateTime, DateTimePatternEnum.YYYY_MM_DD_HH_MM_SS.getPattern()));
	}
}
