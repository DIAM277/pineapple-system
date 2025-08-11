package com.pineapple.entity.query;

import java.math.BigDecimal;
import java.util.Date;


/**
 * 参数
 */
public class DeviceInfoQuery extends BaseParam {


	/**
	 * 主键ID
	 */
	private Integer id;

	/**
	 * 设备编号
	 */
	private String deviceNo;

	private String deviceNoFuzzy;

	/**
	 * 设备名称
	 */
	private String deviceName;

	private String deviceNameFuzzy;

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
	private String lastOnlineTime;

	private String lastOnlineTimeStart;

	private String lastOnlineTimeEnd;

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

	public void setDeviceName(String deviceName){
		this.deviceName = deviceName;
	}

	public String getDeviceName(){
		return this.deviceName;
	}

	public void setDeviceNameFuzzy(String deviceNameFuzzy){
		this.deviceNameFuzzy = deviceNameFuzzy;
	}

	public String getDeviceNameFuzzy(){
		return this.deviceNameFuzzy;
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

	public void setLastOnlineTime(String lastOnlineTime){
		this.lastOnlineTime = lastOnlineTime;
	}

	public String getLastOnlineTime(){
		return this.lastOnlineTime;
	}

	public void setLastOnlineTimeStart(String lastOnlineTimeStart){
		this.lastOnlineTimeStart = lastOnlineTimeStart;
	}

	public String getLastOnlineTimeStart(){
		return this.lastOnlineTimeStart;
	}
	public void setLastOnlineTimeEnd(String lastOnlineTimeEnd){
		this.lastOnlineTimeEnd = lastOnlineTimeEnd;
	}

	public String getLastOnlineTimeEnd(){
		return this.lastOnlineTimeEnd;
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
