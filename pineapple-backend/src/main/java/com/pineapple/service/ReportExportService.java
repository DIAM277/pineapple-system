package com.pineapple.service;

import java.util.List;

import com.pineapple.entity.query.ReportExportQuery;
import com.pineapple.entity.po.ReportExport;
import com.pineapple.entity.vo.PaginationResultVO;


/**
 *  业务接口
 */
public interface ReportExportService {

	/**
	 * 根据条件查询列表
	 */
	List<ReportExport> findListByParam(ReportExportQuery param);

	/**
	 * 根据条件查询列表
	 */
	Integer findCountByParam(ReportExportQuery param);

	/**
	 * 分页查询
	 */
	PaginationResultVO<ReportExport> findListByPage(ReportExportQuery param);

	/**
	 * 新增
	 */
	Integer add(ReportExport bean);

	/**
	 * 批量新增
	 */
	Integer addBatch(List<ReportExport> listBean);

	/**
	 * 批量新增/修改
	 */
	Integer addOrUpdateBatch(List<ReportExport> listBean);

	/**
	 * 多条件更新
	 */
	Integer updateByParam(ReportExport bean,ReportExportQuery param);

	/**
	 * 多条件删除
	 */
	Integer deleteByParam(ReportExportQuery param);

	/**
	 * 根据Id查询对象
	 */
	ReportExport getReportExportById(Integer id);


	/**
	 * 根据Id修改
	 */
	Integer updateReportExportById(ReportExport bean,Integer id);


	/**
	 * 根据Id删除
	 */
	Integer deleteReportExportById(Integer id);

}