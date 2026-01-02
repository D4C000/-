package com.netbar.admin.entity;

import com.netbar.admin.entity.enums.SessionStatusEnum;
import com.netbar.admin.entity.enums.StopTypeEnum;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 上机会话实体类
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SeatSession {
    private Long id;
    
    /**
     * 座位ID
     */
    private Long seatId;
    
    /**
     * 会员ID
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
     * 使用时长（分钟）
     */
    private Integer duration;
    
    /**
     * 费用，使用BigDecimal保证精度
     */
    private BigDecimal cost;
    
    /**
     * 会话状态
     */
    private SessionStatusEnum status = SessionStatusEnum.ONGOING;
    
    /**
     * 下机类型
     */
    private StopTypeEnum stopType;

    private LocalDateTime createTime;
}