package com.pineapple.service;

import java.util.List;

import com.pineapple.entity.query.HarvestDataQuery;
import com.pineapple.entity.po.HarvestData;
import com.pineapple.entity.vo.PaginationResultVO;


/**
 *  业务接口
 */
public interface HarvestDataService {

	/**
	 * 根据条件查询列表
	 */
	List<HarvestData> findListByParam(HarvestDataQuery param);

	/**
	 * 根据条件查询列表
	 */
	Integer findCountByParam(HarvestDataQuery param);

	/**
	 * 分页查询
	 */
	PaginationResultVO<HarvestData> findListByPage(HarvestDataQuery param);

	/**
	 * 新增
	 */
	Integer add(HarvestData bean);

	/**
	 * 批量新增
	 */
	Integer addBatch(List<HarvestData> listBean);

	/**
	 * 批量新增/修改
	 */
	Integer addOrUpdateBatch(List<HarvestData> listBean);

	/**
	 * 多条件更新
	 */
	Integer updateByParam(HarvestData bean,HarvestDataQuery param);

	/**
	 * 多条件删除
	 */
	Integer deleteByParam(HarvestDataQuery param);

	/**
	 * 根据Id查询对象
	 */
	HarvestData getHarvestDataById(Integer id);


	/**
	 * 根据Id修改
	 */
	Integer updateHarvestDataById(HarvestData bean,Integer id);


	/**
	 * 根据Id删除
	 */
	Integer deleteHarvestDataById(Integer id);

}