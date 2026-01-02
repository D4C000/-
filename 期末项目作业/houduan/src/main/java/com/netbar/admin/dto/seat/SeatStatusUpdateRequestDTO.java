package com.netbar.admin.dto.seat;

import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 座位状态更新请求DTO
 */
@Data
@NoArgsConstructor
public class SeatStatusUpdateRequestDTO {
    /**
     * 状态，必填：IDLE(空闲), OCCUPIED(占用), FAULT(故障), OFFLINE(离线)
     */
    private String status;

    /**
     * 故障原因，状态为FAULT时必填
     */
    private String faultReason;
}