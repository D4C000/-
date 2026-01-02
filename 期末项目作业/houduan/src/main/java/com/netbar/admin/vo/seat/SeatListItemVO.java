package com.netbar.admin.vo.seat;

import com.netbar.admin.entity.enums.SeatStatusEnum;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 座位列表项VO
 * 用于座位列表查询
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SeatListItemVO {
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
    private Boolean isOnline;
    private String faultReason;
    private LocalDateTime lastUpdateTime;
}







