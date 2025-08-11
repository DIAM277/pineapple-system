package com.pineapple.service;

import java.util.List;

import com.pineapple.entity.query.HarvesterConfigQuery;
import com.pineapple.entity.po.HarvesterConfig;
import com.pineapple.entity.vo.PaginationResultVO;


/**
 *  业务接口
 */
public interface HarvesterConfigService {

	/**
	 * 根据条件查询列表
	 */
	List<HarvesterConfig> findListByParam(HarvesterConfigQuery param);

	/**
	 * 根据条件查询列表
	 */
	Integer findCountByParam(HarvesterConfigQuery param);

	/**
	 * 分页查询
	 */
	PaginationResultVO<HarvesterConfig> findListByPage(HarvesterConfigQuery param);

	/**
	 * 新增
	 */
	Integer add(HarvesterConfig bean);

	/**
	 * 批量新增
	 */
	Integer addBatch(List<HarvesterConfig> listBean);

	/**
	 * 批量新增/修改
	 */
	Integer addOrUpdateBatch(List<HarvesterConfig> listBean);

	/**
	 * 多条件更新
	 */
	Integer updateByParam(HarvesterConfig bean,HarvesterConfigQuery param);

	/**
	 * 多条件删除
	 */
	Integer deleteByParam(HarvesterConfigQuery param);

	/**
	 * 根据Id查询对象
	 */
	HarvesterConfig getHarvesterConfigById(Integer id);


	/**
	 * 根据Id修改
	 */
	Integer updateHarvesterConfigById(HarvesterConfig bean,Integer id);


	/**
	 * 根据Id删除
	 */
	Integer deleteHarvesterConfigById(Integer id);

}