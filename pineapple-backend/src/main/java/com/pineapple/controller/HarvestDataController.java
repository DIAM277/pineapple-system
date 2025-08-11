package com.pineapple.controller;

import java.util.List;

import com.pineapple.entity.query.HarvestDataQuery;
import com.pineapple.entity.po.HarvestData;
import com.pineapple.entity.vo.ResponseVO;
import com.pineapple.service.HarvestDataService;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 *  Controller
 */
@RestController("harvestDataController")
@RequestMapping("/harvestData")
public class HarvestDataController extends ABaseController{

	@Resource
	private HarvestDataService harvestDataService;
	/**
	 * 根据条件分页查询
	 */
	@RequestMapping("/loadDataList")
	public ResponseVO loadDataList(HarvestDataQuery query){
		return getSuccessResponseVO(harvestDataService.findListByPage(query));
	}

	/**
	 * 新增
	 */
	@RequestMapping("/add")
	public ResponseVO add(@RequestBody HarvestData bean) {
		harvestDataService.add(bean);
		return getSuccessResponseVO(null);
	}

	/**
	 * 批量新增
	 */
	@RequestMapping("/addBatch")
	public ResponseVO addBatch(@RequestBody List<HarvestData> listBean) {
		harvestDataService.addBatch(listBean);
		return getSuccessResponseVO(null);
	}

	/**
	 * 批量新增/修改
	 */
	@RequestMapping("/addOrUpdateBatch")
	public ResponseVO addOrUpdateBatch(@RequestBody List<HarvestData> listBean) {
		harvestDataService.addBatch(listBean);
		return getSuccessResponseVO(null);
	}

	/**
	 * 根据Id查询对象
	 */
	@RequestMapping("/getHarvestDataById")
	public ResponseVO getHarvestDataById(Integer id) {
		return getSuccessResponseVO(harvestDataService.getHarvestDataById(id));
	}

	/**
	 * 根据Id修改对象
	 */
	@RequestMapping("/updateHarvestDataById")
	public ResponseVO updateHarvestDataById(@RequestBody HarvestData bean,Integer id) {
		harvestDataService.updateHarvestDataById(bean,id);
		return getSuccessResponseVO(null);
	}

	/**
	 * 根据Id删除
	 */
	@RequestMapping("/deleteHarvestDataById")
	public ResponseVO deleteHarvestDataById(Integer id) {
		harvestDataService.deleteHarvestDataById(id);
		return getSuccessResponseVO(null);
	}
}