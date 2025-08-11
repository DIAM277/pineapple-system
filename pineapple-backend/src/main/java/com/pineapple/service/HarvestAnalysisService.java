package com.pineapple.service;

import java.util.List;

import com.pineapple.entity.query.HarvestAnalysisQuery;
import com.pineapple.entity.po.HarvestAnalysis;
import com.pineapple.entity.vo.PaginationResultVO;


/**
 *  业务接口
 */
public interface HarvestAnalysisService {

	/**
	 * 根据条件查询列表
	 */
	List<HarvestAnalysis> findListByParam(HarvestAnalysisQuery param);

	/**
	 * 根据条件查询列表
	 */
	Integer findCountByParam(HarvestAnalysisQuery param);

	/**
	 * 分页查询
	 */
	PaginationResultVO<HarvestAnalysis> findListByPage(HarvestAnalysisQuery param);

	/**
	 * 新增
	 */
	Integer add(HarvestAnalysis bean);

	/**
	 * 批量新增
	 */
	Integer addBatch(List<HarvestAnalysis> listBean);

	/**
	 * 批量新增/修改
	 */
	Integer addOrUpdateBatch(List<HarvestAnalysis> listBean);

	/**
	 * 多条件更新
	 */
	Integer updateByParam(HarvestAnalysis bean,HarvestAnalysisQuery param);

	/**
	 * 多条件删除
	 */
	Integer deleteByParam(HarvestAnalysisQuery param);

	/**
	 * 根据Id查询对象
	 */
	HarvestAnalysis getHarvestAnalysisById(Integer id);


	/**
	 * 根据Id修改
	 */
	Integer updateHarvestAnalysisById(HarvestAnalysis bean,Integer id);


	/**
	 * 根据Id删除
	 */
	Integer deleteHarvestAnalysisById(Integer id);

}