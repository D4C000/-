package com.netbar.admin.entity;

import com.netbar.admin.entity.enums.SeatStatusEnum;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 座位实体类
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Seat {
    private Long id;

    /**
     * 座位编号，唯一
     */
    private String seatNumber;
    
    /**
     * 区域
     */
    private String area;
    
    /**
     * 座位状态
     */
    private SeatStatusEnum status = SeatStatusEnum.IDLE;
    
    /**
     * 每小时价格，使用BigDecimal保证精度
     */
    private BigDecimal pricePerHour;

    /**
     * 当前使用会员ID
     */
    private Long currentMemberId;
    
    /**
     * 开始使用时间
     */
    private LocalDateTime startTime;
    
    /**
     * 是否在线
     */
    private Boolean isOnline = true;
    
    /**
     * 故障原因（状态为FAULT时使用）
     */
    private String faultReason;
    
    /**
     * 描述
     */
    private String description;

    private LocalDateTime createTime;
    private LocalDateTime lastUpdateTime;
}