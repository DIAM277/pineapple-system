package com.pineapple.controller;

import java.util.List;

import com.pineapple.entity.query.ReportExportQuery;
import com.pineapple.entity.po.ReportExport;
import com.pineapple.entity.vo.ResponseVO;
import com.pineapple.service.ReportExportService;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 *  Controller
 */
@RestController("reportExportController")
@RequestMapping("/reportExport")
public class ReportExportController extends ABaseController{

	@Resource
	private ReportExportService reportExportService;
	/**
	 * 根据条件分页查询
	 */
	@RequestMapping("/loadDataList")
	public ResponseVO loadDataList(ReportExportQuery query){
		return getSuccessResponseVO(reportExportService.findListByPage(query));
	}

	/**
	 * 新增
	 */
	@RequestMapping("/add")
	public ResponseVO add(@RequestBody ReportExport bean) {
		reportExportService.add(bean);
		return getSuccessResponseVO(null);
	}

	/**
	 * 批量新增
	 */
	@RequestMapping("/addBatch")
	public ResponseVO addBatch(@RequestBody List<ReportExport> listBean) {
		reportExportService.addBatch(listBean);
		return getSuccessResponseVO(null);
	}

	/**
	 * 批量新增/修改
	 */
	@RequestMapping("/addOrUpdateBatch")
	public ResponseVO addOrUpdateBatch(@RequestBody List<ReportExport> listBean) {
		reportExportService.addBatch(listBean);
		return getSuccessResponseVO(null);
	}

	/**
	 * 根据Id查询对象
	 */
	@RequestMapping("/getReportExportById")
	public ResponseVO getReportExportById(Integer id) {
		return getSuccessResponseVO(reportExportService.getReportExportById(id));
	}

	/**
	 * 根据Id修改对象
	 */
	@RequestMapping("/updateReportExportById")
	public ResponseVO updateReportExportById(@RequestBody ReportExport bean,Integer id) {
		reportExportService.updateReportExportById(bean,id);
		return getSuccessResponseVO(null);
	}

	/**
	 * 根据Id删除
	 */
	@RequestMapping("/deleteReportExportById")
	public ResponseVO deleteReportExportById(Integer id) {
		reportExportService.deleteReportExportById(id);
		return getSuccessResponseVO(null);
	}
}