package com.pineapple.controller;

import java.math.BigDecimal;
import java.util.List;

import com.pineapple.dto.HarvestEffectDto;
import com.pineapple.entity.query.HarvestEffectQuery;
import com.pineapple.entity.po.HarvestEffect;
import com.pineapple.entity.query.HarvesterConfigQuery;
import com.pineapple.entity.vo.ResponseVO;
import com.pineapple.exception.BusinessException;
import com.pineapple.service.HarvestEffectService;
import com.pineapple.utils.CopyTools;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 *  Controller
 */
@RestController("harvestEffectController")
@RequestMapping("/harvestEffect")
public class HarvestEffectController extends ABaseController{

	@Resource
	private HarvestEffectService harvestEffectService;
	/**
	 * 根据条件分页查询
	 */
	@RequestMapping("/loadDataList")
	public ResponseVO loadDataList(HarvestEffectQuery query){
		return getSuccessResponseVO(harvestEffectService.findListByPage(query));
	}

	/**
	 * 新增
	 */
//	@RequestMapping("/add")
//	public ResponseVO add(HarvestEffect bean) {
//		harvestEffectService.add(bean);
//		return getSuccessResponseVO(null);
//	}

	/**
	 * 批量新增
	 */
	@RequestMapping("/addBatch")
	public ResponseVO addBatch(@RequestBody List<HarvestEffect> listBean) {
		harvestEffectService.addBatch(listBean);
		return getSuccessResponseVO(null);
	}

	/**
	 * 批量新增/修改
	 */
	@RequestMapping("/addOrUpdateBatch")
	public ResponseVO addOrUpdateBatch(@RequestBody List<HarvestEffect> listBean) {
		harvestEffectService.addBatch(listBean);
		return getSuccessResponseVO(null);
	}

	/**
	 * 根据Id查询对象
	 */
	@RequestMapping("/getHarvestEffectById")
	public ResponseVO getHarvestEffectById(Integer id) {
		return getSuccessResponseVO(harvestEffectService.getHarvestEffectById(id));
	}

	/**
	 * 根据Id修改对象
	 */
//	@RequestMapping("/updateHarvestEffectById")
//	public ResponseVO updateHarvestEffectById(@RequestBody HarvestEffect bean,Integer id) {
//		harvestEffectService.updateHarvestEffectById(bean,id);
//		return getSuccessResponseVO(null);
//	}

	/**
	 * 根据Id删除
	 */
	@RequestMapping("/deleteHarvestEffectById")
	public ResponseVO deleteHarvestEffectById(Integer id) {
		harvestEffectService.deleteHarvestEffectById(id);
		return getSuccessResponseVO(null);
	}

	/**
	 * 新增记录
	 * @param harvestEffectDto
	 * @return
	 */
	@RequestMapping("/add")
	public ResponseVO add(@RequestBody HarvestEffectDto harvestEffectDto){
		// 参数校验
		if (harvestEffectDto.getPlantTotal() == null || harvestEffectDto.getPlantTotal() <= 0) {
			throw new BusinessException("植株总数必须大于0");
		}
		if (harvestEffectDto.getConveyorTotal() == null || harvestEffectDto.getConveyorTotal() <= 0) {
			throw new BusinessException("输送植株总数必须大于0");
		}
		if (harvestEffectDto.getSuccessFeed() == null || harvestEffectDto.getSuccessFeed() < 0) {
			throw new BusinessException("成功植株数量不能为负数");
		}
		if (harvestEffectDto.getSuccessConveyor() == null || harvestEffectDto.getSuccessConveyor() < 0) {
			throw new BusinessException("成功输送植株数不能为负数");
		}
		if (harvestEffectDto.getDamageTotal() == null || harvestEffectDto.getDamageTotal() < 0) {
			throw new BusinessException("损伤植株数不能为负数");
		}
		HarvestEffect harvestEffect = CopyTools.copy(harvestEffectDto, HarvestEffect.class);

		// 使用 BigDecimal 进行精确计算，避免除零错误
		BigDecimal plantTotal = new BigDecimal(harvestEffectDto.getPlantTotal());
		BigDecimal conveyorTotal = new BigDecimal(harvestEffectDto.getConveyorTotal());
		BigDecimal pickSuccessRate = BigDecimal.ZERO;
		if (harvestEffectDto.getSuccessFeed() != null && harvestEffectDto.getSuccessFeed() > 0) {
			pickSuccessRate = new BigDecimal(harvestEffectDto.getSuccessFeed())
					.divide(plantTotal, 4, BigDecimal.ROUND_HALF_UP)
					.multiply(BigDecimal.valueOf(100));
		}
		BigDecimal conveyorSuccessRate = BigDecimal.ZERO;
		if (harvestEffectDto.getSuccessConveyor() != null && harvestEffectDto.getSuccessConveyor() > 0) {
			conveyorSuccessRate = new BigDecimal(harvestEffectDto.getSuccessConveyor())
					.divide(conveyorTotal, 4, BigDecimal.ROUND_HALF_UP)
					.multiply(BigDecimal.valueOf(100));
		}
		BigDecimal harvestDamageRate = BigDecimal.ZERO;
		if (harvestEffectDto.getDamageTotal() != null && harvestEffectDto.getDamageTotal() > 0) {
			harvestDamageRate = new BigDecimal(harvestEffectDto.getDamageTotal())
					.divide(plantTotal, 4, BigDecimal.ROUND_HALF_UP)
					.multiply(BigDecimal.valueOf(100));
		}
		harvestEffect.setPickSuccessRate(pickSuccessRate);
		harvestEffect.setConveyorSuccessRate(conveyorSuccessRate);
		harvestEffect.setHarvestDamageRate(harvestDamageRate);
		harvestEffectService.add(harvestEffect);
		return getSuccessResponseVO(null);
	}

	/**
	 * 根据ID修改记录
	 * @param id
	 * @param harvestEffectDto
	 * @return
	 */
	@RequestMapping("/updateHarvestEffectById")
	public ResponseVO update(Integer id, @RequestBody HarvestEffectDto harvestEffectDto) {
		// 参数校验
		if (id == null || id <= 0) {
			throw new BusinessException("参数错误");
		}
		if (harvestEffectDto.getPlantTotal() == null || harvestEffectDto.getPlantTotal() <= 0) {
			throw new BusinessException("植株总数必须大于0");
		}
		if (harvestEffectDto.getConveyorTotal() == null || harvestEffectDto.getConveyorTotal() <= 0) {
			throw new BusinessException("输送植株总数必须大于0");
		}
		if (harvestEffectDto.getSuccessFeed() == null || harvestEffectDto.getSuccessFeed() < 0) {
			throw new BusinessException("成功植株数量不能为负数");
		}
		if (harvestEffectDto.getSuccessConveyor() == null || harvestEffectDto.getSuccessConveyor() < 0) {
			throw new BusinessException("成功输送植株数不能为负数");
		}
		if (harvestEffectDto.getDamageTotal() == null || harvestEffectDto.getDamageTotal() < 0) {
			throw new BusinessException("损伤植株数不能为负数");
		}

		HarvestEffect harvestEffect = CopyTools.copy(harvestEffectDto, HarvestEffect.class);

		// 使用 BigDecimal 进行精确计算，避免除零错误
		BigDecimal plantTotal = new BigDecimal(harvestEffectDto.getPlantTotal());
		BigDecimal conveyorTotal = new BigDecimal(harvestEffectDto.getConveyorTotal());
		BigDecimal pickSuccessRate = BigDecimal.ZERO;
		if (harvestEffectDto.getSuccessFeed() != null && harvestEffectDto.getSuccessFeed() > 0) {
			pickSuccessRate = new BigDecimal(harvestEffectDto.getSuccessFeed())
					.divide(plantTotal, 4, BigDecimal.ROUND_HALF_UP)
					.multiply(BigDecimal.valueOf(100));
		}
		BigDecimal conveyorSuccessRate = BigDecimal.ZERO;
		if (harvestEffectDto.getSuccessConveyor() != null && harvestEffectDto.getSuccessConveyor() > 0) {
			conveyorSuccessRate = new BigDecimal(harvestEffectDto.getSuccessConveyor())
					.divide(conveyorTotal, 4, BigDecimal.ROUND_HALF_UP)
					.multiply(BigDecimal.valueOf(100));
		}
		BigDecimal harvestDamageRate = BigDecimal.ZERO;
		if (harvestEffectDto.getDamageTotal() != null && harvestEffectDto.getDamageTotal() > 0) {
			harvestDamageRate = new BigDecimal(harvestEffectDto.getDamageTotal())
					.divide(plantTotal, 4, BigDecimal.ROUND_HALF_UP)
					.multiply(BigDecimal.valueOf(100));
		}

		harvestEffect.setPickSuccessRate(pickSuccessRate);
		harvestEffect.setConveyorSuccessRate(conveyorSuccessRate);
		harvestEffect.setHarvestDamageRate(harvestDamageRate);

		harvestEffectService.updateHarvestEffectById(harvestEffect, id);
		return getSuccessResponseVO(null);
	}

	// 根据采收类名搜索（支持模糊搜索）
	@RequestMapping("/searchByType")
	public ResponseVO searchByName(String type) {
		HarvestEffectQuery query = new HarvestEffectQuery();
		query.setHarvestTypeFuzzy(type);
		return getSuccessResponseVO(harvestEffectService.findListByParam(query));
	}

}