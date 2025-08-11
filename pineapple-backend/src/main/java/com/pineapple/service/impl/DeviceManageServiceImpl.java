package com.pineapple.service.impl;

import java.util.List;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import com.pineapple.entity.enums.PageSize;
import com.pineapple.entity.query.DeviceManageQuery;
import com.pineapple.entity.po.DeviceManage;
import com.pineapple.entity.vo.PaginationResultVO;
import com.pineapple.entity.query.SimplePage;
import com.pineapple.mappers.DeviceManageMapper;
import com.pineapple.service.DeviceManageService;
import com.pineapple.utils.StringTools;


/**
 *  业务接口实现
 */
@Service("deviceManageService")
public class DeviceManageServiceImpl implements DeviceManageService {

	@Resource
	private DeviceManageMapper<DeviceManage, DeviceManageQuery> deviceManageMapper;

	/**
	 * 根据条件查询列表
	 */
	@Override
	public List<DeviceManage> findListByParam(DeviceManageQuery param) {
		return this.deviceManageMapper.selectList(param);
	}

	/**
	 * 根据条件查询列表
	 */
	@Override
	public Integer findCountByParam(DeviceManageQuery param) {
		return this.deviceManageMapper.selectCount(param);
	}

	/**
	 * 分页查询方法
	 */
	@Override
	public PaginationResultVO<DeviceManage> findListByPage(DeviceManageQuery param) {
		int count = this.findCountByParam(param);
		int pageSize = param.getPageSize() == null ? PageSize.SIZE15.getSize() : param.getPageSize();

		SimplePage page = new SimplePage(param.getPageNo(), count, pageSize);
		param.setSimplePage(page);
		List<DeviceManage> list = this.findListByParam(param);
		PaginationResultVO<DeviceManage> result = new PaginationResultVO(count, page.getPageSize(), page.getPageNo(), page.getPageTotal(), list);
		return result;
	}

	/**
	 * 新增
	 */
	@Override
	public Integer add(DeviceManage bean) {
		return this.deviceManageMapper.insert(bean);
	}

	/**
	 * 批量新增
	 */
	@Override
	public Integer addBatch(List<DeviceManage> listBean) {
		if (listBean == null || listBean.isEmpty()) {
			return 0;
		}
		return this.deviceManageMapper.insertBatch(listBean);
	}

	/**
	 * 批量新增或者修改
	 */
	@Override
	public Integer addOrUpdateBatch(List<DeviceManage> listBean) {
		if (listBean == null || listBean.isEmpty()) {
			return 0;
		}
		return this.deviceManageMapper.insertOrUpdateBatch(listBean);
	}

	/**
	 * 多条件更新
	 */
	@Override
	public Integer updateByParam(DeviceManage bean, DeviceManageQuery param) {
		StringTools.checkParam(param);
		return this.deviceManageMapper.updateByParam(bean, param);
	}

	/**
	 * 多条件删除
	 */
	@Override
	public Integer deleteByParam(DeviceManageQuery param) {
		StringTools.checkParam(param);
		return this.deviceManageMapper.deleteByParam(param);
	}

	/**
	 * 根据Id获取对象
	 */
	@Override
	public DeviceManage getDeviceManageById(Integer id) {
		return this.deviceManageMapper.selectById(id);
	}

	/**
	 * 根据Id修改
	 */
	@Override
	public Integer updateDeviceManageById(DeviceManage bean, Integer id) {
		return this.deviceManageMapper.updateById(bean, id);
	}

	/**
	 * 根据Id删除
	 */
	@Override
	public Integer deleteDeviceManageById(Integer id) {
		return this.deviceManageMapper.deleteById(id);
	}
}