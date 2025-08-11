package com.pineapple.controller;

import java.util.List;

import com.pineapple.entity.query.DeviceManageQuery;
import com.pineapple.entity.po.DeviceManage;
import com.pineapple.entity.vo.ResponseVO;
import com.pineapple.service.DeviceManageService;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 *  Controller
 */
@RestController("deviceManageController")
@RequestMapping("/deviceManage")
public class DeviceManageController extends ABaseController{

	@Resource
	private DeviceManageService deviceManageService;
	/**
	 * 根据条件分页查询
	 */
	@RequestMapping("/loadDataList")
	public ResponseVO loadDataList(DeviceManageQuery query){
		return getSuccessResponseVO(deviceManageService.findListByPage(query));
	}

	/**
	 * 新增
	 */
	@RequestMapping("/add")
	public ResponseVO add(@RequestBody DeviceManage bean) {
		deviceManageService.add(bean);
		return getSuccessResponseVO(null);
	}

	/**
	 * 批量新增
	 */
	@RequestMapping("/addBatch")
	public ResponseVO addBatch(@RequestBody List<DeviceManage> listBean) {
		deviceManageService.addBatch(listBean);
		return getSuccessResponseVO(null);
	}

	/**
	 * 批量新增/修改
	 */
	@RequestMapping("/addOrUpdateBatch")
	public ResponseVO addOrUpdateBatch(@RequestBody List<DeviceManage> listBean) {
		deviceManageService.addBatch(listBean);
		return getSuccessResponseVO(null);
	}

	/**
	 * 根据Id查询对象
	 */
	@RequestMapping("/getDeviceManageById")
	public ResponseVO getDeviceManageById(Integer id) {
		return getSuccessResponseVO(deviceManageService.getDeviceManageById(id));
	}

	/**
	 * 根据Id修改对象
	 */
	@RequestMapping("/updateDeviceManageById")
	public ResponseVO updateDeviceManageById(@RequestBody DeviceManage bean,Integer id) {
		deviceManageService.updateDeviceManageById(bean,id);
		return getSuccessResponseVO(null);
	}

	/**
	 * 根据Id删除
	 */
	@RequestMapping("/deleteDeviceManageById")
	public ResponseVO deleteDeviceManageById(Integer id) {
		deviceManageService.deleteDeviceManageById(id);
		return getSuccessResponseVO(null);
	}
}