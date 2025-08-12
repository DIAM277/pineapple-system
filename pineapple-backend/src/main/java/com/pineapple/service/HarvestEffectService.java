package com.pineapple.service;

import java.util.List;

import com.pineapple.entity.query.HarvestEffectQuery;
import com.pineapple.entity.po.HarvestEffect;
import com.pineapple.entity.vo.PaginationResultVO;


/**
 *  业务接口
 */
public interface HarvestEffectService {

	/**
	 * 根据条件查询列表
	 */
	List<HarvestEffect> findListByParam(HarvestEffectQuery param);

	/**
	 * 根据条件查询列表
	 */
	Integer findCountByParam(HarvestEffectQuery param);

	/**
	 * 分页查询
	 */
	PaginationResultVO<HarvestEffect> findListByPage(HarvestEffectQuery param);

	/**
	 * 新增
	 */
	Integer add(HarvestEffect bean);

	/**
	 * 批量新增
	 */
	Integer addBatch(List<HarvestEffect> listBean);

	/**
	 * 批量新增/修改
	 */
	Integer addOrUpdateBatch(List<HarvestEffect> listBean);

	/**
	 * 多条件更新
	 */
	Integer updateByParam(HarvestEffect bean,HarvestEffectQuery param);

	/**
	 * 多条件删除
	 */
	Integer deleteByParam(HarvestEffectQuery param);

	/**
	 * 根据Id查询对象
	 */
	HarvestEffect getHarvestEffectById(Integer id);


	/**
	 * 根据Id修改
	 */
	Integer updateHarvestEffectById(HarvestEffect bean,Integer id);


	/**
	 * 根据Id删除
	 */
	Integer deleteHarvestEffectById(Integer id);

}