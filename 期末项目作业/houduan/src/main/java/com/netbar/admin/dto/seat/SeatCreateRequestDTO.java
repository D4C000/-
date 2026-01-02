package com.netbar.admin.dto.seat;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * 座位创建请求DTO
 */
@Data
@NoArgsConstructor
public class SeatCreateRequestDTO {
    /**
     * 座位编号，必填，唯一
     */
    private String seatNumber;

    /**
     * 区域，必填
     */
    private String area;

    /**
     * 每小时价格，必填，必须大于0
     */
    private BigDecimal pricePerHour;

    /**
     * 描述
     */
    private String description;
}