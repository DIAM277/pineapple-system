package com.pineapple.service.impl;

import java.util.List;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import com.pineapple.entity.enums.PageSize;
import com.pineapple.entity.query.HarvestEffectQuery;
import com.pineapple.entity.po.HarvestEffect;
import com.pineapple.entity.vo.PaginationResultVO;
import com.pineapple.entity.query.SimplePage;
import com.pineapple.mappers.HarvestEffectMapper;
import com.pineapple.service.HarvestEffectService;
import com.pineapple.utils.StringTools;


/**
 *  业务接口实现
 */
@Service("harvestEffectService")
public class HarvestEffectServiceImpl implements HarvestEffectService {

	@Resource
	private HarvestEffectMapper<HarvestEffect, HarvestEffectQuery> harvestEffectMapper;

	/**
	 * 根据条件查询列表
	 */
	@Override
	public List<HarvestEffect> findListByParam(HarvestEffectQuery param) {
		return this.harvestEffectMapper.selectList(param);
	}

	/**
	 * 根据条件查询列表
	 */
	@Override
	public Integer findCountByParam(HarvestEffectQuery param) {
		return this.harvestEffectMapper.selectCount(param);
	}

	/**
	 * 分页查询方法
	 */
	@Override
	public PaginationResultVO<HarvestEffect> findListByPage(HarvestEffectQuery param) {
		int count = this.findCountByParam(param);
		int pageSize = param.getPageSize() == null ? PageSize.SIZE15.getSize() : param.getPageSize();

		SimplePage page = new SimplePage(param.getPageNo(), count, pageSize);
		param.setSimplePage(page);
		List<HarvestEffect> list = this.findListByParam(param);
		PaginationResultVO<HarvestEffect> result = new PaginationResultVO(count, page.getPageSize(), page.getPageNo(), page.getPageTotal(), list);
		return result;
	}

	/**
	 * 新增
	 */
	@Override
	public Integer add(HarvestEffect bean) {
		return this.harvestEffectMapper.insert(bean);
	}

	/**
	 * 批量新增
	 */
	@Override
	public Integer addBatch(List<HarvestEffect> listBean) {
		if (listBean == null || listBean.isEmpty()) {
			return 0;
		}
		return this.harvestEffectMapper.insertBatch(listBean);
	}

	/**
	 * 批量新增或者修改
	 */
	@Override
	public Integer addOrUpdateBatch(List<HarvestEffect> listBean) {
		if (listBean == null || listBean.isEmpty()) {
			return 0;
		}
		return this.harvestEffectMapper.insertOrUpdateBatch(listBean);
	}

	/**
	 * 多条件更新
	 */
	@Override
	public Integer updateByParam(HarvestEffect bean, HarvestEffectQuery param) {
		StringTools.checkParam(param);
		return this.harvestEffectMapper.updateByParam(bean, param);
	}

	/**
	 * 多条件删除
	 */
	@Override
	public Integer deleteByParam(HarvestEffectQuery param) {
		StringTools.checkParam(param);
		return this.harvestEffectMapper.deleteByParam(param);
	}

	/**
	 * 根据Id获取对象
	 */
	@Override
	public HarvestEffect getHarvestEffectById(Integer id) {
		return this.harvestEffectMapper.selectById(id);
	}

	/**
	 * 根据Id修改
	 */
	@Override
	public Integer updateHarvestEffectById(HarvestEffect bean, Integer id) {
		return this.harvestEffectMapper.updateById(bean, id);
	}

	/**
	 * 根据Id删除
	 */
	@Override
	public Integer deleteHarvestEffectById(Integer id) {
		return this.harvestEffectMapper.deleteById(id);
	}
}