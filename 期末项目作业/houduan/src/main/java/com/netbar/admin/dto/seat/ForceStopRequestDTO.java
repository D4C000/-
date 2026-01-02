package com.netbar.admin.dto.seat;

import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 强制下机请求DTO
 */
@Data
@NoArgsConstructor
public class ForceStopRequestDTO {
    /**
     * 强制下机原因
     */
    private String reason;
}