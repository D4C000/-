package com.netbar.admin.dto.seat;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * 上机会话查询请求DTO
 */
@Data
@NoArgsConstructor
public class SeatSessionQueryDTO {
    /**
     * 页码，默认1
     */
    private Integer page = 1;

    /**
     * 每页数量，默认10
     */
    private Integer size = 10;

    /**
     * 座位ID筛选
     */
    private Long seatId;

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
     * 状态筛选：ONGOING(进行中), COMPLETED(已完成)
     */
    private String status;
}