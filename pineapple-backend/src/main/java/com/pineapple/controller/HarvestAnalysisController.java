package com.pineapple.controller;

import java.util.List;

import com.pineapple.entity.query.HarvestAnalysisQuery;
import com.pineapple.entity.po.HarvestAnalysis;
import com.pineapple.entity.vo.ResponseVO;
import com.pineapple.service.HarvestAnalysisService;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 *  Controller
 */
@RestController("harvestAnalysisController")
@RequestMapping("/harvestAnalysis")
public class HarvestAnalysisController extends ABaseController{

	@Resource
	private HarvestAnalysisService harvestAnalysisService;
	/**
	 * 根据条件分页查询
	 */
	@RequestMapping("/loadDataList")
	public ResponseVO loadDataList(HarvestAnalysisQuery query){
		return getSuccessResponseVO(harvestAnalysisService.findListByPage(query));
	}

	/**
	 * 新增
	 */
	@RequestMapping("/add")
	public ResponseVO add(@RequestBody HarvestAnalysis bean) {
		harvestAnalysisService.add(bean);
		return getSuccessResponseVO(null);
	}

	/**
	 * 批量新增
	 */
	@RequestMapping("/addBatch")
	public ResponseVO addBatch(@RequestBody List<HarvestAnalysis> listBean) {
		harvestAnalysisService.addBatch(listBean);
		return getSuccessResponseVO(null);
	}

	/**
	 * 批量新增/修改
	 */
	@RequestMapping("/addOrUpdateBatch")
	public ResponseVO addOrUpdateBatch(@RequestBody List<HarvestAnalysis> listBean) {
		harvestAnalysisService.addBatch(listBean);
		return getSuccessResponseVO(null);
	}

	/**
	 * 根据Id查询对象
	 */
	@RequestMapping("/getHarvestAnalysisById")
	public ResponseVO getHarvestAnalysisById(Integer id) {
		return getSuccessResponseVO(harvestAnalysisService.getHarvestAnalysisById(id));
	}

	/**
	 * 根据Id修改对象
	 */
	@RequestMapping("/updateHarvestAnalysisById")
	public ResponseVO updateHarvestAnalysisById(@RequestBody HarvestAnalysis bean,Integer id) {
		harvestAnalysisService.updateHarvestAnalysisById(bean,id);
		return getSuccessResponseVO(null);
	}

	/**
	 * 根据Id删除
	 */
	@RequestMapping("/deleteHarvestAnalysisById")
	public ResponseVO deleteHarvestAnalysisById(Integer id) {
		harvestAnalysisService.deleteHarvestAnalysisById(id);
		return getSuccessResponseVO(null);
	}
}