package com.netbar.admin.vo.seat;

import com.netbar.admin.entity.enums.SessionStatusEnum;
import com.netbar.admin.entity.enums.StopTypeEnum;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 上机记录VO
 * 用于上机记录的展示，包含座位号和会员名称等关联信息
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SeatSessionVO {
    private Long id;
    private Long seatId;
    private String seatNumber;
    private Long memberId;
    private String memberName;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    /**
     * 使用时长（分钟）
     */
    private Integer duration;
    /**
     * 费用
     */
    private BigDecimal cost;
    private SessionStatusEnum status;
    private StopTypeEnum stopType;
    private LocalDateTime createTime;
}







