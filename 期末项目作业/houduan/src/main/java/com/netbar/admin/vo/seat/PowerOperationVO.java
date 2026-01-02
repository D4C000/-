package com.netbar.admin.vo.seat;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * 开关机操作响应VO
 * 用于远程开关机操作的响应
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PowerOperationVO {
    private Long seatId;
    private String seatNumber;
    private String action;
    private String status;
    private LocalDateTime executeTime;
}







