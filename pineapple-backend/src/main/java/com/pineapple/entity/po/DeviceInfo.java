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
public class DeviceInfo implements Serializable {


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
	 * 在线状态 1在线 0离线
	 */
	private Integer onlineStatus;

	/**
	 * 运行状态 0空闲 1工作 2维护 3故障
	 */
	private Integer runningStatus;

	/**
	 * 电量
	 */
	private BigDecimal battery;

	/**
	 * 油耗量
	 */
	private BigDecimal oilConsumption;

	/**
	 * 工作时长
	 */
	private Integer workDuration;

	/**
	 * 最后上线时间
	 */
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
	@DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private Date lastOnlineTime;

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

	public void setOnlineStatus(Integer onlineStatus){
		this.onlineStatus = onlineStatus;
	}

	public Integer getOnlineStatus(){
		return this.onlineStatus;
	}

	public void setRunningStatus(Integer runningStatus){
		this.runningStatus = runningStatus;
	}

	public Integer getRunningStatus(){
		return this.runningStatus;
	}

	public void setBattery(BigDecimal battery){
		this.battery = battery;
	}

	public BigDecimal getBattery(){
		return this.battery;
	}

	public void setOilConsumption(BigDecimal oilConsumption){
		this.oilConsumption = oilConsumption;
	}

	public BigDecimal getOilConsumption(){
		return this.oilConsumption;
	}

	public void setWorkDuration(Integer workDuration){
		this.workDuration = workDuration;
	}

	public Integer getWorkDuration(){
		return this.workDuration;
	}

	public void setLastOnlineTime(Date lastOnlineTime){
		this.lastOnlineTime = lastOnlineTime;
	}

	public Date getLastOnlineTime(){
		return this.lastOnlineTime;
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
		return "主键ID:"+(id == null ? "空" : id)+"，设备编号:"+(deviceNo == null ? "空" : deviceNo)+"，设备名称:"+(deviceName == null ? "空" : deviceName)+"，在线状态 1在线 0离线:"+(onlineStatus == null ? "空" : onlineStatus)+"，运行状态 0空闲 1工作 2维护 3故障:"+(runningStatus == null ? "空" : runningStatus)+"，电量:"+(battery == null ? "空" : battery)+"，油耗量:"+(oilConsumption == null ? "空" : oilConsumption)+"，工作时长:"+(workDuration == null ? "空" : workDuration)+"，最后上线时间:"+(lastOnlineTime == null ? "空" : DateUtil.format(lastOnlineTime, DateTimePatternEnum.YYYY_MM_DD_HH_MM_SS.getPattern()))+"，创建时间:"+(createTime == null ? "空" : DateUtil.format(createTime, DateTimePatternEnum.YYYY_MM_DD_HH_MM_SS.getPattern()))+"，更新时间:"+(updateTime == null ? "空" : DateUtil.format(updateTime, DateTimePatternEnum.YYYY_MM_DD_HH_MM_SS.getPattern()));
	}
}
