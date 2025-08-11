package com.pineapple.service.impl;

import java.util.List;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import com.pineapple.entity.enums.PageSize;
import com.pineapple.entity.query.HarvesterConfigQuery;
import com.pineapple.entity.po.HarvesterConfig;
import com.pineapple.entity.vo.PaginationResultVO;
import com.pineapple.entity.query.SimplePage;
import com.pineapple.mappers.HarvesterConfigMapper;
import com.pineapple.service.HarvesterConfigService;
import com.pineapple.utils.StringTools;


/**
 *  业务接口实现
 */
@Service("harvesterConfigService")
public class HarvesterConfigServiceImpl implements HarvesterConfigService {

	@Resource
	private HarvesterConfigMapper<HarvesterConfig, HarvesterConfigQuery> harvesterConfigMapper;

	/**
	 * 根据条件查询列表
	 */
	@Override
	public List<HarvesterConfig> findListByParam(HarvesterConfigQuery param) {
		return this.harvesterConfigMapper.selectList(param);
	}

	/**
	 * 根据条件查询列表
	 */
	@Override
	public Integer findCountByParam(HarvesterConfigQuery param) {
		return this.harvesterConfigMapper.selectCount(param);
	}

	/**
	 * 分页查询方法
	 */
	@Override
	public PaginationResultVO<HarvesterConfig> findListByPage(HarvesterConfigQuery param) {
		int count = this.findCountByParam(param);
		int pageSize = param.getPageSize() == null ? PageSize.SIZE15.getSize() : param.getPageSize();

		SimplePage page = new SimplePage(param.getPageNo(), count, pageSize);
		param.setSimplePage(page);
		List<HarvesterConfig> list = this.findListByParam(param);
		PaginationResultVO<HarvesterConfig> result = new PaginationResultVO(count, page.getPageSize(), page.getPageNo(), page.getPageTotal(), list);
		return result;
	}

	/**
	 * 新增
	 */
	@Override
	public Integer add(HarvesterConfig bean) {
		return this.harvesterConfigMapper.insert(bean);
	}

	/**
	 * 批量新增
	 */
	@Override
	public Integer addBatch(List<HarvesterConfig> listBean) {
		if (listBean == null || listBean.isEmpty()) {
			return 0;
		}
		return this.harvesterConfigMapper.insertBatch(listBean);
	}

	/**
	 * 批量新增或者修改
	 */
	@Override
	public Integer addOrUpdateBatch(List<HarvesterConfig> listBean) {
		if (listBean == null || listBean.isEmpty()) {
			return 0;
		}
		return this.harvesterConfigMapper.insertOrUpdateBatch(listBean);
	}

	/**
	 * 多条件更新
	 */
	@Override
	public Integer updateByParam(HarvesterConfig bean, HarvesterConfigQuery param) {
		StringTools.checkParam(param);
		return this.harvesterConfigMapper.updateByParam(bean, param);
	}

	/**
	 * 多条件删除
	 */
	@Override
	public Integer deleteByParam(HarvesterConfigQuery param) {
		StringTools.checkParam(param);
		return this.harvesterConfigMapper.deleteByParam(param);
	}

	/**
	 * 根据Id获取对象
	 */
	@Override
	public HarvesterConfig getHarvesterConfigById(Integer id) {
		return this.harvesterConfigMapper.selectById(id);
	}

	/**
	 * 根据Id修改
	 */
	@Override
	public Integer updateHarvesterConfigById(HarvesterConfig bean, Integer id) {
		return this.harvesterConfigMapper.updateById(bean, id);
	}

	/**
	 * 根据Id删除
	 */
	@Override
	public Integer deleteHarvesterConfigById(Integer id) {
		return this.harvesterConfigMapper.deleteById(id);
	}
}