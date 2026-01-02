package com.netbar.admin.vo.seat;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 强制下机响应VO
 * 用于强制下机操作的响应
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ForceStopVO {
    private Long seatId;
    private String seatNumber;
    private Long memberId;
    private String memberName;
    /**
     * 使用时长（分钟）
     */
    private Integer duration;
    /**
     * 费用
     */
    private BigDecimal cost;
    private BigDecimal balanceBefore;
    private BigDecimal balanceAfter;
    private LocalDateTime stopTime;
}







