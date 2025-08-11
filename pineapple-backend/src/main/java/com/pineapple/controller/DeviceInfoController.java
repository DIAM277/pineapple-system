package com.pineapple.controller;

import java.util.List;

import com.pineapple.entity.query.DeviceInfoQuery;
import com.pineapple.entity.po.DeviceInfo;
import com.pineapple.entity.vo.ResponseVO;
import com.pineapple.service.DeviceInfoService;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 *  Controller
 */
@RestController("deviceInfoController")
@RequestMapping("/deviceInfo")
public class DeviceInfoController extends ABaseController{

	@Resource
	private DeviceInfoService deviceInfoService;
	/**
	 * 根据条件分页查询
	 */
	@RequestMapping("/loadDataList")
	public ResponseVO loadDataList(DeviceInfoQuery query){
		return getSuccessResponseVO(deviceInfoService.findListByPage(query));
	}

	/**
	 * 新增
	 */
	@RequestMapping("/add")
	public ResponseVO add(@RequestBody DeviceInfo bean) {
		deviceInfoService.add(bean);
		return getSuccessResponseVO(null);
	}

	/**
	 * 批量新增
	 */
	@RequestMapping("/addBatch")
	public ResponseVO addBatch(@RequestBody List<DeviceInfo> listBean) {
		deviceInfoService.addBatch(listBean);
		return getSuccessResponseVO(null);
	}

	/**
	 * 批量新增/修改
	 */
	@RequestMapping("/addOrUpdateBatch")
	public ResponseVO addOrUpdateBatch(@RequestBody List<DeviceInfo> listBean) {
		deviceInfoService.addBatch(listBean);
		return getSuccessResponseVO(null);
	}

	/**
	 * 根据Id查询对象
	 */
	@RequestMapping("/getDeviceInfoById")
	public ResponseVO getDeviceInfoById(Integer id) {
		return getSuccessResponseVO(deviceInfoService.getDeviceInfoById(id));
	}

	/**
	 * 根据Id修改对象
	 */
	@RequestMapping("/updateDeviceInfoById")
	public ResponseVO updateDeviceInfoById(@RequestBody DeviceInfo bean,Integer id) {
		deviceInfoService.updateDeviceInfoById(bean,id);
		return getSuccessResponseVO(null);
	}

	/**
	 * 根据Id删除
	 */
	@RequestMapping("/deleteDeviceInfoById")
	public ResponseVO deleteDeviceInfoById(Integer id) {
		deviceInfoService.deleteDeviceInfoById(id);
		return getSuccessResponseVO(null);
	}
}