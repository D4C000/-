package com.netbar.admin.dto.seat;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * 座位更新请求DTO
 */
@Data
@NoArgsConstructor
public class SeatUpdateRequestDTO {
    /**
     * 座位编号
     */
    private String seatNumber;

    /**
     * 区域
     */
    private String area;

    /**
     * 每小时价格，必须大于0
     */
    private BigDecimal pricePerHour;

    /**
     * 状态：IDLE(空闲), FAULT(故障), OFFLINE(离线)
     */
    private String status;

    /**
     * 描述
     */
    private String description;
}