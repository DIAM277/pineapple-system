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
public class HarvesterConfig implements Serializable {


	/**
	 * 主键ID
	 */
	private Integer id;

	/**
	 * 配置编号
	 */
	private String configNo;

	/**
	 * 采收类名
	 */
	private String harvestType;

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
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
	@DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private Date createTime;

	/**
	 * 修改时间
	 */
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
	@DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private Date updateTime;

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

	public void setHarvestType(String harvestType){
		this.harvestType = harvestType;
	}

	public String getHarvestType(){
		return this.harvestType;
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

	public void setIsDeleted(Integer isDeleted){
		this.isDeleted = isDeleted;
	}

	public Integer getIsDeleted(){
		return this.isDeleted;
	}

	@Override
	public String toString (){
		return "主键ID:"+(id == null ? "空" : id)+"，配置编号:"+(configNo == null ? "空" : configNo)+"，采收类名:"+(harvestType == null ? "空" : harvestType)+"，输送链角度:"+(conveyorAngle == null ? "空" : conveyorAngle)+"，输送链转速:"+(conveyorSpeed == null ? "空" : conveyorSpeed)+"，柔性杆转速:"+(flexibleRodSpeed == null ? "空" : flexibleRodSpeed)+"，履带机前进速度:"+(crawlerSpeed == null ? "空" : crawlerSpeed)+"，创建时间:"+(createTime == null ? "空" : DateUtil.format(createTime, DateTimePatternEnum.YYYY_MM_DD_HH_MM_SS.getPattern()))+"，修改时间:"+(updateTime == null ? "空" : DateUtil.format(updateTime, DateTimePatternEnum.YYYY_MM_DD_HH_MM_SS.getPattern()))+"，1正常 0删除:"+(isDeleted == null ? "空" : isDeleted);
	}
}
