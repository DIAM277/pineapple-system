package com.pineapple.service.impl;

import java.util.List;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import com.pineapple.entity.enums.PageSize;
import com.pineapple.entity.query.ReportExportQuery;
import com.pineapple.entity.po.ReportExport;
import com.pineapple.entity.vo.PaginationResultVO;
import com.pineapple.entity.query.SimplePage;
import com.pineapple.mappers.ReportExportMapper;
import com.pineapple.service.ReportExportService;
import com.pineapple.utils.StringTools;


/**
 *  业务接口实现
 */
@Service("reportExportService")
public class ReportExportServiceImpl implements ReportExportService {

	@Resource
	private ReportExportMapper<ReportExport, ReportExportQuery> reportExportMapper;

	/**
	 * 根据条件查询列表
	 */
	@Override
	public List<ReportExport> findListByParam(ReportExportQuery param) {
		return this.reportExportMapper.selectList(param);
	}

	/**
	 * 根据条件查询列表
	 */
	@Override
	public Integer findCountByParam(ReportExportQuery param) {
		return this.reportExportMapper.selectCount(param);
	}

	/**
	 * 分页查询方法
	 */
	@Override
	public PaginationResultVO<ReportExport> findListByPage(ReportExportQuery param) {
		int count = this.findCountByParam(param);
		int pageSize = param.getPageSize() == null ? PageSize.SIZE15.getSize() : param.getPageSize();

		SimplePage page = new SimplePage(param.getPageNo(), count, pageSize);
		param.setSimplePage(page);
		List<ReportExport> list = this.findListByParam(param);
		PaginationResultVO<ReportExport> result = new PaginationResultVO(count, page.getPageSize(), page.getPageNo(), page.getPageTotal(), list);
		return result;
	}

	/**
	 * 新增
	 */
	@Override
	public Integer add(ReportExport bean) {
		return this.reportExportMapper.insert(bean);
	}

	/**
	 * 批量新增
	 */
	@Override
	public Integer addBatch(List<ReportExport> listBean) {
		if (listBean == null || listBean.isEmpty()) {
			return 0;
		}
		return this.reportExportMapper.insertBatch(listBean);
	}

	/**
	 * 批量新增或者修改
	 */
	@Override
	public Integer addOrUpdateBatch(List<ReportExport> listBean) {
		if (listBean == null || listBean.isEmpty()) {
			return 0;
		}
		return this.reportExportMapper.insertOrUpdateBatch(listBean);
	}

	/**
	 * 多条件更新
	 */
	@Override
	public Integer updateByParam(ReportExport bean, ReportExportQuery param) {
		StringTools.checkParam(param);
		return this.reportExportMapper.updateByParam(bean, param);
	}

	/**
	 * 多条件删除
	 */
	@Override
	public Integer deleteByParam(ReportExportQuery param) {
		StringTools.checkParam(param);
		return this.reportExportMapper.deleteByParam(param);
	}

	/**
	 * 根据Id获取对象
	 */
	@Override
	public ReportExport getReportExportById(Integer id) {
		return this.reportExportMapper.selectById(id);
	}

	/**
	 * 根据Id修改
	 */
	@Override
	public Integer updateReportExportById(ReportExport bean, Integer id) {
		return this.reportExportMapper.updateById(bean, id);
	}

	/**
	 * 根据Id删除
	 */
	@Override
	public Integer deleteReportExportById(Integer id) {
		return this.reportExportMapper.deleteById(id);
	}
}