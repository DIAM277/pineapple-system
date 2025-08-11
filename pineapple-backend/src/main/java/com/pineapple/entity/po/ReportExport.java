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
public class ReportExport implements Serializable {


	/**
	 * 主键ID
	 */
	private Integer id;

	/**
	 * 报表编号
	 */
	private String reportNo;

	/**
	 * 报表名称
	 */
	private String reportName;

	/**
	 * 报表类型 1采收日报 2采收周报 3采收月报 4设备状态报表 5故障统计报表 6产量统计报表 7效率分析报表 8自定义报表
	 */
	private Integer reportType;

	/**
	 * 导出人
	 */
	private String exporter;

	/**
	 * 数据范围 1全部数据 2选中数据 3自定义范围
	 */
	private Integer dataScope;

	/**
	 * 导出状态 1已导出 2导出失败
	 */
	private Integer exportStatus;

	/**
	 * 导出格式 1.PDF 2.Excel 3.CSV 4.Word
	 */
	private Integer exportFormat;

	/**
	 * 创建时间
	 */
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
	@DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private Date createTime;

	/**
	 * 导出时间
	 */
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
	@DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private Date exportTime;


	public void setId(Integer id){
		this.id = id;
	}

	public Integer getId(){
		return this.id;
	}

	public void setReportNo(String reportNo){
		this.reportNo = reportNo;
	}

	public String getReportNo(){
		return this.reportNo;
	}

	public void setReportName(String reportName){
		this.reportName = reportName;
	}

	public String getReportName(){
		return this.reportName;
	}

	public void setReportType(Integer reportType){
		this.reportType = reportType;
	}

	public Integer getReportType(){
		return this.reportType;
	}

	public void setExporter(String exporter){
		this.exporter = exporter;
	}

	public String getExporter(){
		return this.exporter;
	}

	public void setDataScope(Integer dataScope){
		this.dataScope = dataScope;
	}

	public Integer getDataScope(){
		return this.dataScope;
	}

	public void setExportStatus(Integer exportStatus){
		this.exportStatus = exportStatus;
	}

	public Integer getExportStatus(){
		return this.exportStatus;
	}

	public void setExportFormat(Integer exportFormat){
		this.exportFormat = exportFormat;
	}

	public Integer getExportFormat(){
		return this.exportFormat;
	}

	public void setCreateTime(Date createTime){
		this.createTime = createTime;
	}

	public Date getCreateTime(){
		return this.createTime;
	}

	public void setExportTime(Date exportTime){
		this.exportTime = exportTime;
	}

	public Date getExportTime(){
		return this.exportTime;
	}

	@Override
	public String toString (){
		return "主键ID:"+(id == null ? "空" : id)+"，报表编号:"+(reportNo == null ? "空" : reportNo)+"，报表名称:"+(reportName == null ? "空" : reportName)+"，报表类型 1采收日报 2采收周报 3采收月报 4设备状态报表 5故障统计报表 6产量统计报表 7效率分析报表 8自定义报表:"+(reportType == null ? "空" : reportType)+"，导出人:"+(exporter == null ? "空" : exporter)+"，数据范围 1全部数据 2选中数据 3自定义范围:"+(dataScope == null ? "空" : dataScope)+"，导出状态 1已导出 2导出失败:"+(exportStatus == null ? "空" : exportStatus)+"，导出格式 1.PDF 2.Excel 3.CSV 4.Word:"+(exportFormat == null ? "空" : exportFormat)+"，创建时间:"+(createTime == null ? "空" : DateUtil.format(createTime, DateTimePatternEnum.YYYY_MM_DD_HH_MM_SS.getPattern()))+"，导出时间:"+(exportTime == null ? "空" : DateUtil.format(exportTime, DateTimePatternEnum.YYYY_MM_DD_HH_MM_SS.getPattern()));
	}
}
