package com.pineapple.service.impl;

import java.util.List;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import com.pineapple.entity.enums.PageSize;
import com.pineapple.entity.query.DeviceInfoQuery;
import com.pineapple.entity.po.DeviceInfo;
import com.pineapple.entity.vo.PaginationResultVO;
import com.pineapple.entity.query.SimplePage;
import com.pineapple.mappers.DeviceInfoMapper;
import com.pineapple.service.DeviceInfoService;
import com.pineapple.utils.StringTools;


/**
 *  业务接口实现
 */
@Service("deviceInfoService")
public class DeviceInfoServiceImpl implements DeviceInfoService {

	@Resource
	private DeviceInfoMapper<DeviceInfo, DeviceInfoQuery> deviceInfoMapper;

	/**
	 * 根据条件查询列表
	 */
	@Override
	public List<DeviceInfo> findListByParam(DeviceInfoQuery param) {
		return this.deviceInfoMapper.selectList(param);
	}

	/**
	 * 根据条件查询列表
	 */
	@Override
	public Integer findCountByParam(DeviceInfoQuery param) {
		return this.deviceInfoMapper.selectCount(param);
	}

	/**
	 * 分页查询方法
	 */
	@Override
	public PaginationResultVO<DeviceInfo> findListByPage(DeviceInfoQuery param) {
		int count = this.findCountByParam(param);
		int pageSize = param.getPageSize() == null ? PageSize.SIZE15.getSize() : param.getPageSize();

		SimplePage page = new SimplePage(param.getPageNo(), count, pageSize);
		param.setSimplePage(page);
		List<DeviceInfo> list = this.findListByParam(param);
		PaginationResultVO<DeviceInfo> result = new PaginationResultVO(count, page.getPageSize(), page.getPageNo(), page.getPageTotal(), list);
		return result;
	}

	/**
	 * 新增
	 */
	@Override
	public Integer add(DeviceInfo bean) {
		return this.deviceInfoMapper.insert(bean);
	}

	/**
	 * 批量新增
	 */
	@Override
	public Integer addBatch(List<DeviceInfo> listBean) {
		if (listBean == null || listBean.isEmpty()) {
			return 0;
		}
		return this.deviceInfoMapper.insertBatch(listBean);
	}

	/**
	 * 批量新增或者修改
	 */
	@Override
	public Integer addOrUpdateBatch(List<DeviceInfo> listBean) {
		if (listBean == null || listBean.isEmpty()) {
			return 0;
		}
		return this.deviceInfoMapper.insertOrUpdateBatch(listBean);
	}

	/**
	 * 多条件更新
	 */
	@Override
	public Integer updateByParam(DeviceInfo bean, DeviceInfoQuery param) {
		StringTools.checkParam(param);
		return this.deviceInfoMapper.updateByParam(bean, param);
	}

	/**
	 * 多条件删除
	 */
	@Override
	public Integer deleteByParam(DeviceInfoQuery param) {
		StringTools.checkParam(param);
		return this.deviceInfoMapper.deleteByParam(param);
	}

	/**
	 * 根据Id获取对象
	 */
	@Override
	public DeviceInfo getDeviceInfoById(Integer id) {
		return this.deviceInfoMapper.selectById(id);
	}

	/**
	 * 根据Id修改
	 */
	@Override
	public Integer updateDeviceInfoById(DeviceInfo bean, Integer id) {
		return this.deviceInfoMapper.updateById(bean, id);
	}

	/**
	 * 根据Id删除
	 */
	@Override
	public Integer deleteDeviceInfoById(Integer id) {
		return this.deviceInfoMapper.deleteById(id);
	}
}