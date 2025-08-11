package com.pineapple.service;

import java.util.List;

import com.pineapple.entity.query.DeviceInfoQuery;
import com.pineapple.entity.po.DeviceInfo;
import com.pineapple.entity.vo.PaginationResultVO;


/**
 *  业务接口
 */
public interface DeviceInfoService {

	/**
	 * 根据条件查询列表
	 */
	List<DeviceInfo> findListByParam(DeviceInfoQuery param);

	/**
	 * 根据条件查询列表
	 */
	Integer findCountByParam(DeviceInfoQuery param);

	/**
	 * 分页查询
	 */
	PaginationResultVO<DeviceInfo> findListByPage(DeviceInfoQuery param);

	/**
	 * 新增
	 */
	Integer add(DeviceInfo bean);

	/**
	 * 批量新增
	 */
	Integer addBatch(List<DeviceInfo> listBean);

	/**
	 * 批量新增/修改
	 */
	Integer addOrUpdateBatch(List<DeviceInfo> listBean);

	/**
	 * 多条件更新
	 */
	Integer updateByParam(DeviceInfo bean,DeviceInfoQuery param);

	/**
	 * 多条件删除
	 */
	Integer deleteByParam(DeviceInfoQuery param);

	/**
	 * 根据Id查询对象
	 */
	DeviceInfo getDeviceInfoById(Integer id);


	/**
	 * 根据Id修改
	 */
	Integer updateDeviceInfoById(DeviceInfo bean,Integer id);


	/**
	 * 根据Id删除
	 */
	Integer deleteDeviceInfoById(Integer id);

}