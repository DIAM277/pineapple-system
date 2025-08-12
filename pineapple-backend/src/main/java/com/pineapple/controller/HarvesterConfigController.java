package com.pineapple.controller;

import java.util.List;

import com.pineapple.entity.query.HarvesterConfigQuery;
import com.pineapple.entity.po.HarvesterConfig;
import com.pineapple.entity.vo.ResponseVO;
import com.pineapple.service.HarvesterConfigService;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 *  Controller
 */
@RestController("harvesterConfigController")
@RequestMapping("/harvesterConfig")
public class HarvesterConfigController extends ABaseController{

	@Resource
	private HarvesterConfigService harvesterConfigService;
	/**
	 * 根据条件分页查询
	 */
	@RequestMapping("/loadDataList")
	public ResponseVO loadDataList(HarvesterConfigQuery query){
		return getSuccessResponseVO(harvesterConfigService.findListByPage(query));
	}

	/**
	 * 新增
	 */
	@RequestMapping("/add")
	public ResponseVO add(@RequestBody HarvesterConfig bean) {
		harvesterConfigService.add(bean);
		return getSuccessResponseVO(null);
	}

	/**
	 * 批量新增
	 */
	@RequestMapping("/addBatch")
	public ResponseVO addBatch(@RequestBody List<HarvesterConfig> listBean) {
		harvesterConfigService.addBatch(listBean);
		return getSuccessResponseVO(null);
	}

	/**
	 * 批量新增/修改
	 */
	@RequestMapping("/addOrUpdateBatch")
	public ResponseVO addOrUpdateBatch(@RequestBody List<HarvesterConfig> listBean) {
		harvesterConfigService.addBatch(listBean);
		return getSuccessResponseVO(null);
	}

	/**
	 * 根据Id查询对象
	 */
	@RequestMapping("/getHarvesterConfigById")
	public ResponseVO getHarvesterConfigById(Integer id) {
		return getSuccessResponseVO(harvesterConfigService.getHarvesterConfigById(id));
	}

	/**
	 * 根据Id修改对象
	 */
	@RequestMapping("/updateHarvesterConfigById")
	public ResponseVO updateHarvesterConfigById(@RequestBody HarvesterConfig bean,Integer id) {
		harvesterConfigService.updateHarvesterConfigById(bean,id);
		return getSuccessResponseVO(null);
	}

	/**
	 * 根据Id删除
	 */
	@RequestMapping("/deleteHarvesterConfigById")
	public ResponseVO deleteHarvesterConfigById(Integer id) {
		harvesterConfigService.deleteHarvesterConfigById(id);
		return getSuccessResponseVO(null);
	}

	// 根据采收类名搜索（支持模糊搜索）
	@RequestMapping("/searchByType")
	public ResponseVO searchByName(String type) {
		HarvesterConfigQuery query = new HarvesterConfigQuery();
		query.setHarvestTypeFuzzy(type);
		return getSuccessResponseVO(harvesterConfigService.findListByParam(query));
	}
}