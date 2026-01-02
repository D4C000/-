package com.netbar.admin.vo.seat;

import com.netbar.admin.entity.enums.SeatStatusEnum;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * 座位创建响应VO
 * 用于座位创建成功后返回的信息
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SeatCreateVO {
    private Long id;
    private String seatNumber;
    private String area;
    private SeatStatusEnum status;
    private BigDecimal pricePerHour;
}







