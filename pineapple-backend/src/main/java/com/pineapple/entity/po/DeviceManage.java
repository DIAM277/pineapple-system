package com.pineapple.entity.po;

import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.Date;
import com.pineapple.entity.enums.DateTimePatternEnum;
import com.pineapple.utils.DateUtil;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;


/**
 * 
 */
public class DeviceManage implements Serializable {


	/**
	 * 主键ID
	 */
	private Integer id;

	/**
	 * 设备编号
	 */
	private String deviceNo;

	/**
	 * 设备名称
	 */
	private String deviceName;

	/**
	 * 设备型号
	 */
	private String deviceMode1;

	/**
	 * 购买日期
	 */
	@JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
	@DateTimeFormat(pattern = "yyyy-MM-dd")
	private Date purchaseDate;

	/**
	 * 使用年限
	 */
	private Integer serviceLife;

	/**
	 * 设备状态 1在用 2闲置 3维修 4报废
	 */
	private Integer deviceStatus;

	/**
	 * 保养状态 1正常 2过期
	 */
	private Integer maintainStatus;

	/**
	 * 上次保养时间
	 */
	@JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
	@DateTimeFormat(pattern = "yyyy-MM-dd")
	private Date lastMaintainDate;

	/**
	 * 下次保养时间
	 */
	@JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
	@DateTimeFormat(pattern = "yyyy-MM-dd")
	private Date nextMaintainDate;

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

	public void setDeviceNo(String deviceNo){
		this.deviceNo = deviceNo;
	}

	public String getDeviceNo(){
		return this.deviceNo;
	}

	public void setDeviceName(String deviceName){
		this.deviceName = deviceName;
	}

	public String getDeviceName(){
		return this.deviceName;
	}

	public void setDeviceMode1(String deviceMode1){
		this.deviceMode1 = deviceMode1;
	}

	public String getDeviceMode1(){
		return this.deviceMode1;
	}

	public void setPurchaseDate(Date purchaseDate){
		this.purchaseDate = purchaseDate;
	}

	public Date getPurchaseDate(){
		return this.purchaseDate;
	}

	public void setServiceLife(Integer serviceLife){
		this.serviceLife = serviceLife;
	}

	public Integer getServiceLife(){
		return this.serviceLife;
	}

	public void setDeviceStatus(Integer deviceStatus){
		this.deviceStatus = deviceStatus;
	}

	public Integer getDeviceStatus(){
		return this.deviceStatus;
	}

	public void setMaintainStatus(Integer maintainStatus){
		this.maintainStatus = maintainStatus;
	}

	public Integer getMaintainStatus(){
		return this.maintainStatus;
	}

	public void setLastMaintainDate(Date lastMaintainDate){
		this.lastMaintainDate = lastMaintainDate;
	}

	public Date getLastMaintainDate(){
		return this.lastMaintainDate;
	}

	public void setNextMaintainDate(Date nextMaintainDate){
		this.nextMaintainDate = nextMaintainDate;
	}

	public Date getNextMaintainDate(){
		return this.nextMaintainDate;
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
		return "主键ID:"+(id == null ? "空" : id)+"，设备编号:"+(deviceNo == null ? "空" : deviceNo)+"，设备名称:"+(deviceName == null ? "空" : deviceName)+"，设备型号:"+(deviceMode1 == null ? "空" : deviceMode1)+"，购买日期:"+(purchaseDate == null ? "空" : DateUtil.format(purchaseDate, DateTimePatternEnum.YYYY_MM_DD.getPattern()))+"，使用年限:"+(serviceLife == null ? "空" : serviceLife)+"，设备状态 1在用 2闲置 3维修 4报废:"+(deviceStatus == null ? "空" : deviceStatus)+"，保养状态 1正常 2过期:"+(maintainStatus == null ? "空" : maintainStatus)+"，上次保养时间:"+(lastMaintainDate == null ? "空" : DateUtil.format(lastMaintainDate, DateTimePatternEnum.YYYY_MM_DD.getPattern()))+"，下次保养时间:"+(nextMaintainDate == null ? "空" : DateUtil.format(nextMaintainDate, DateTimePatternEnum.YYYY_MM_DD.getPattern()))+"，创建时间:"+(createTime == null ? "空" : DateUtil.format(createTime, DateTimePatternEnum.YYYY_MM_DD_HH_MM_SS.getPattern()))+"，更新时间:"+(updateTime == null ? "空" : DateUtil.format(updateTime, DateTimePatternEnum.YYYY_MM_DD_HH_MM_SS.getPattern()));
	}
}
