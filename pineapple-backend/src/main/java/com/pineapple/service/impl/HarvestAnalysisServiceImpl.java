package com.pineapple.service.impl;

import java.util.List;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import com.pineapple.entity.enums.PageSize;
import com.pineapple.entity.query.HarvestAnalysisQuery;
import com.pineapple.entity.po.HarvestAnalysis;
import com.pineapple.entity.vo.PaginationResultVO;
import com.pineapple.entity.query.SimplePage;
import com.pineapple.mappers.HarvestAnalysisMapper;
import com.pineapple.service.HarvestAnalysisService;
import com.pineapple.utils.StringTools;


/**
 *  业务接口实现
 */
@Service("harvestAnalysisService")
public class HarvestAnalysisServiceImpl implements HarvestAnalysisService {

	@Resource
	private HarvestAnalysisMapper<HarvestAnalysis, HarvestAnalysisQuery> harvestAnalysisMapper;

	/**
	 * 根据条件查询列表
	 */
	@Override
	public List<HarvestAnalysis> findListByParam(HarvestAnalysisQuery param) {
		return this.harvestAnalysisMapper.selectList(param);
	}

	/**
	 * 根据条件查询列表
	 */
	@Override
	public Integer findCountByParam(HarvestAnalysisQuery param) {
		return this.harvestAnalysisMapper.selectCount(param);
	}

	/**
	 * 分页查询方法
	 */
	@Override
	public PaginationResultVO<HarvestAnalysis> findListByPage(HarvestAnalysisQuery param) {
		int count = this.findCountByParam(param);
		int pageSize = param.getPageSize() == null ? PageSize.SIZE15.getSize() : param.getPageSize();

		SimplePage page = new SimplePage(param.getPageNo(), count, pageSize);
		param.setSimplePage(page);
		List<HarvestAnalysis> list = this.findListByParam(param);
		PaginationResultVO<HarvestAnalysis> result = new PaginationResultVO(count, page.getPageSize(), page.getPageNo(), page.getPageTotal(), list);
		return result;
	}

	/**
	 * 新增
	 */
	@Override
	public Integer add(HarvestAnalysis bean) {
		return this.harvestAnalysisMapper.insert(bean);
	}

	/**
	 * 批量新增
	 */
	@Override
	public Integer addBatch(List<HarvestAnalysis> listBean) {
		if (listBean == null || listBean.isEmpty()) {
			return 0;
		}
		return this.harvestAnalysisMapper.insertBatch(listBean);
	}

	/**
	 * 批量新增或者修改
	 */
	@Override
	public Integer addOrUpdateBatch(List<HarvestAnalysis> listBean) {
		if (listBean == null || listBean.isEmpty()) {
			return 0;
		}
		return this.harvestAnalysisMapper.insertOrUpdateBatch(listBean);
	}

	/**
	 * 多条件更新
	 */
	@Override
	public Integer updateByParam(HarvestAnalysis bean, HarvestAnalysisQuery param) {
		StringTools.checkParam(param);
		return this.harvestAnalysisMapper.updateByParam(bean, param);
	}

	/**
	 * 多条件删除
	 */
	@Override
	public Integer deleteByParam(HarvestAnalysisQuery param) {
		StringTools.checkParam(param);
		return this.harvestAnalysisMapper.deleteByParam(param);
	}

	/**
	 * 根据Id获取对象
	 */
	@Override
	public HarvestAnalysis getHarvestAnalysisById(Integer id) {
		return this.harvestAnalysisMapper.selectById(id);
	}

	/**
	 * 根据Id修改
	 */
	@Override
	public Integer updateHarvestAnalysisById(HarvestAnalysis bean, Integer id) {
		return this.harvestAnalysisMapper.updateById(bean, id);
	}

	/**
	 * 根据Id删除
	 */
	@Override
	public Integer deleteHarvestAnalysisById(Integer id) {
		return this.harvestAnalysisMapper.deleteById(id);
	}
}