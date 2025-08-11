package com.pineapple.service;

import java.util.List;

import com.pineapple.entity.query.DeviceManageQuery;
import com.pineapple.entity.po.DeviceManage;
import com.pineapple.entity.vo.PaginationResultVO;


/**
 *  业务接口
 */
public interface DeviceManageService {

	/**
	 * 根据条件查询列表
	 */
	List<DeviceManage> findListByParam(DeviceManageQuery param);

	/**
	 * 根据条件查询列表
	 */
	Integer findCountByParam(DeviceManageQuery param);

	/**
	 * 分页查询
	 */
	PaginationResultVO<DeviceManage> findListByPage(DeviceManageQuery param);

	/**
	 * 新增
	 */
	Integer add(DeviceManage bean);

	/**
	 * 批量新增
	 */
	Integer addBatch(List<DeviceManage> listBean);

	/**
	 * 批量新增/修改
	 */
	Integer addOrUpdateBatch(List<DeviceManage> listBean);

	/**
	 * 多条件更新
	 */
	Integer updateByParam(DeviceManage bean,DeviceManageQuery param);

	/**
	 * 多条件删除
	 */
	Integer deleteByParam(DeviceManageQuery param);

	/**
	 * 根据Id查询对象
	 */
	DeviceManage getDeviceManageById(Integer id);


	/**
	 * 根据Id修改
	 */
	Integer updateDeviceManageById(DeviceManage bean,Integer id);


	/**
	 * 根据Id删除
	 */
	Integer deleteDeviceManageById(Integer id);

}