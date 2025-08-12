package com.pineapple.dto;

import lombok.Data;

import java.io.Serializable;

@Data
public class HarvestEffectDto implements Serializable {

    /**
     * 植株总数
     */
    private Integer plantTotal;

    /**
     * 成功植株数量
     */
    private Integer successFeed;

    /**
     * 成功输送植株数
     */
    private Integer successConveyor;

    /**
     * 损伤植株数
     */
    private Integer damageTotal;

    /**
     * 采收类名
     */
    private String harvestType;

    /**
     * 输送植株总数
     */
    private Integer conveyorTotal;


    /**
     * 成功采运植株数
     */
    private Integer successTransport;
}
