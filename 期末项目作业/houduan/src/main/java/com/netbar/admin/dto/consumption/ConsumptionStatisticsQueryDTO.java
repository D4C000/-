package com.netbar.admin.dto.consumption;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * 消费统计查询请求DTO
 */
@Data
@NoArgsConstructor
public class ConsumptionStatisticsQueryDTO {
    /**
     * 开始时间，默认当天
     */
    private LocalDateTime startTime;

    /**
     * 结束时间，默认当天
     */
    private LocalDateTime endTime;

    /**
     * 会员ID筛选
     */
    private Long memberId;
}