package com.netbar.admin.vo.seat;

import com.netbar.admin.entity.enums.SeatStatusEnum;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 座位详情VO
 * 用于座位详情查询，包含关联的会员信息等
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SeatVO {
    private Long id;
    private String seatNumber;
    private String area;
    private SeatStatusEnum status;
    private BigDecimal pricePerHour;
    private Long currentMemberId;
    private String currentMemberName;
    private LocalDateTime startTime;
    /**
     * 已使用时长（分钟）
     */
    private Integer duration;
    /**
     * 预计费用（当前使用时）
     */
    private BigDecimal estimatedCost;
    private Boolean isOnline;
    private String faultReason;
    private String description;
    private LocalDateTime createTime;
    private LocalDateTime lastUpdateTime;
}







