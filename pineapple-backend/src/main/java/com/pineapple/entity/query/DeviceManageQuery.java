package com.pineapple.entity.query;

import java.util.Date;


/**
 * 参数
 */
public class DeviceManageQuery extends BaseParam {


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
	 * 设备型号
	 */
	private String deviceMode1;

	private String deviceMode1Fuzzy;

	/**
	 * 购买日期
	 */
	private String purchaseDate;

	private String purchaseDateStart;

	private String purchaseDateEnd;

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
	private String lastMaintainDate;

	private String lastMaintainDateStart;

	private String lastMaintainDateEnd;

	/**
	 * 下次保养时间
	 */
	private String nextMaintainDate;

	private String nextMaintainDateStart;

	private String nextMaintainDateEnd;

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

	public void setDeviceMode1(String deviceMode1){
		this.deviceMode1 = deviceMode1;
	}

	public String getDeviceMode1(){
		return this.deviceMode1;
	}

	public void setDeviceMode1Fuzzy(String deviceMode1Fuzzy){
		this.deviceMode1Fuzzy = deviceMode1Fuzzy;
	}

	public String getDeviceMode1Fuzzy(){
		return this.deviceMode1Fuzzy;
	}

	public void setPurchaseDate(String purchaseDate){
		this.purchaseDate = purchaseDate;
	}

	public String getPurchaseDate(){
		return this.purchaseDate;
	}

	public void setPurchaseDateStart(String purchaseDateStart){
		this.purchaseDateStart = purchaseDateStart;
	}

	public String getPurchaseDateStart(){
		return this.purchaseDateStart;
	}
	public void setPurchaseDateEnd(String purchaseDateEnd){
		this.purchaseDateEnd = purchaseDateEnd;
	}

	public String getPurchaseDateEnd(){
		return this.purchaseDateEnd;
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

	public void setLastMaintainDate(String lastMaintainDate){
		this.lastMaintainDate = lastMaintainDate;
	}

	public String getLastMaintainDate(){
		return this.lastMaintainDate;
	}

	public void setLastMaintainDateStart(String lastMaintainDateStart){
		this.lastMaintainDateStart = lastMaintainDateStart;
	}

	public String getLastMaintainDateStart(){
		return this.lastMaintainDateStart;
	}
	public void setLastMaintainDateEnd(String lastMaintainDateEnd){
		this.lastMaintainDateEnd = lastMaintainDateEnd;
	}

	public String getLastMaintainDateEnd(){
		return this.lastMaintainDateEnd;
	}

	public void setNextMaintainDate(String nextMaintainDate){
		this.nextMaintainDate = nextMaintainDate;
	}

	public String getNextMaintainDate(){
		return this.nextMaintainDate;
	}

	public void setNextMaintainDateStart(String nextMaintainDateStart){
		this.nextMaintainDateStart = nextMaintainDateStart;
	}

	public String getNextMaintainDateStart(){
		return this.nextMaintainDateStart;
	}
	public void setNextMaintainDateEnd(String nextMaintainDateEnd){
		this.nextMaintainDateEnd = nextMaintainDateEnd;
	}

	public String getNextMaintainDateEnd(){
		return this.nextMaintainDateEnd;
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
