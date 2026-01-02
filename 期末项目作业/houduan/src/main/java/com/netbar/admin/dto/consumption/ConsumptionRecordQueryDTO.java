package com.netbar.admin.dto.consumption;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * 消费记录查询请求DTO
 */
@Data
@NoArgsConstructor
public class ConsumptionRecordQueryDTO {
    /**
     * 页码，默认1
     */
    private Integer page = 1;

    /**
     * 每页数量，默认10
     */
    private Integer size = 10;

    /**
     * 会员ID筛选
     */
    private Long memberId;

    /**
     * 开始时间
     */
    private LocalDateTime startTime;

    /**
     * 结束时间
     */
    private LocalDateTime endTime;

    /**
     * 消费类型筛选：PC_FEE(上机费), ORDER(点餐), OTHER(其他)
     */
    private String type;
}