package com.pineapple.entity.query;

import java.util.Date;


/**
 * 参数
 */
public class ReportExportQuery extends BaseParam {


	/**
	 * 主键ID
	 */
	private Integer id;

	/**
	 * 报表编号
	 */
	private String reportNo;

	private String reportNoFuzzy;

	/**
	 * 报表名称
	 */
	private String reportName;

	private String reportNameFuzzy;

	/**
	 * 报表类型 1采收日报 2采收周报 3采收月报 4设备状态报表 5故障统计报表 6产量统计报表 7效率分析报表 8自定义报表
	 */
	private Integer reportType;

	/**
	 * 导出人
	 */
	private String exporter;

	private String exporterFuzzy;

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
	private String createTime;

	private String createTimeStart;

	private String createTimeEnd;

	/**
	 * 导出时间
	 */
	private String exportTime;

	private String exportTimeStart;

	private String exportTimeEnd;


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

	public void setReportNoFuzzy(String reportNoFuzzy){
		this.reportNoFuzzy = reportNoFuzzy;
	}

	public String getReportNoFuzzy(){
		return this.reportNoFuzzy;
	}

	public void setReportName(String reportName){
		this.reportName = reportName;
	}

	public String getReportName(){
		return this.reportName;
	}

	public void setReportNameFuzzy(String reportNameFuzzy){
		this.reportNameFuzzy = reportNameFuzzy;
	}

	public String getReportNameFuzzy(){
		return this.reportNameFuzzy;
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

	public void setExporterFuzzy(String exporterFuzzy){
		this.exporterFuzzy = exporterFuzzy;
	}

	public String getExporterFuzzy(){
		return this.exporterFuzzy;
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

	public void setExportTime(String exportTime){
		this.exportTime = exportTime;
	}

	public String getExportTime(){
		return this.exportTime;
	}

	public void setExportTimeStart(String exportTimeStart){
		this.exportTimeStart = exportTimeStart;
	}

	public String getExportTimeStart(){
		return this.exportTimeStart;
	}
	public void setExportTimeEnd(String exportTimeEnd){
		this.exportTimeEnd = exportTimeEnd;
	}

	public String getExportTimeEnd(){
		return this.exportTimeEnd;
	}

}
