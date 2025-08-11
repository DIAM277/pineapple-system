package com.pineapple.service.impl;

import java.util.List;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import com.pineapple.entity.enums.PageSize;
import com.pineapple.entity.query.HarvestDataQuery;
import com.pineapple.entity.po.HarvestData;
import com.pineapple.entity.vo.PaginationResultVO;
import com.pineapple.entity.query.SimplePage;
import com.pineapple.mappers.HarvestDataMapper;
import com.pineapple.service.HarvestDataService;
import com.pineapple.utils.StringTools;


/**
 *  业务接口实现
 */
@Service("harvestDataService")
public class HarvestDataServiceImpl implements HarvestDataService {

	@Resource
	private HarvestDataMapper<HarvestData, HarvestDataQuery> harvestDataMapper;

	/**
	 * 根据条件查询列表
	 */
	@Override
	public List<HarvestData> findListByParam(HarvestDataQuery param) {
		return this.harvestDataMapper.selectList(param);
	}

	/**
	 * 根据条件查询列表
	 */
	@Override
	public Integer findCountByParam(HarvestDataQuery param) {
		return this.harvestDataMapper.selectCount(param);
	}

	/**
	 * 分页查询方法
	 */
	@Override
	public PaginationResultVO<HarvestData> findListByPage(HarvestDataQuery param) {
		int count = this.findCountByParam(param);
		int pageSize = param.getPageSize() == null ? PageSize.SIZE15.getSize() : param.getPageSize();

		SimplePage page = new SimplePage(param.getPageNo(), count, pageSize);
		param.setSimplePage(page);
		List<HarvestData> list = this.findListByParam(param);
		PaginationResultVO<HarvestData> result = new PaginationResultVO(count, page.getPageSize(), page.getPageNo(), page.getPageTotal(), list);
		return result;
	}

	/**
	 * 新增
	 */
	@Override
	public Integer add(HarvestData bean) {
		return this.harvestDataMapper.insert(bean);
	}

	/**
	 * 批量新增
	 */
	@Override
	public Integer addBatch(List<HarvestData> listBean) {
		if (listBean == null || listBean.isEmpty()) {
			return 0;
		}
		return this.harvestDataMapper.insertBatch(listBean);
	}

	/**
	 * 批量新增或者修改
	 */
	@Override
	public Integer addOrUpdateBatch(List<HarvestData> listBean) {
		if (listBean == null || listBean.isEmpty()) {
			return 0;
		}
		return this.harvestDataMapper.insertOrUpdateBatch(listBean);
	}

	/**
	 * 多条件更新
	 */
	@Override
	public Integer updateByParam(HarvestData bean, HarvestDataQuery param) {
		StringTools.checkParam(param);
		return this.harvestDataMapper.updateByParam(bean, param);
	}

	/**
	 * 多条件删除
	 */
	@Override
	public Integer deleteByParam(HarvestDataQuery param) {
		StringTools.checkParam(param);
		return this.harvestDataMapper.deleteByParam(param);
	}

	/**
	 * 根据Id获取对象
	 */
	@Override
	public HarvestData getHarvestDataById(Integer id) {
		return this.harvestDataMapper.selectById(id);
	}

	/**
	 * 根据Id修改
	 */
	@Override
	public Integer updateHarvestDataById(HarvestData bean, Integer id) {
		return this.harvestDataMapper.updateById(bean, id);
	}

	/**
	 * 根据Id删除
	 */
	@Override
	public Integer deleteHarvestDataById(Integer id) {
		return this.harvestDataMapper.deleteById(id);
	}
}