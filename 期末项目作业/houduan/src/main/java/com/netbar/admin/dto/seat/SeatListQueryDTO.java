package com.netbar.admin.dto.seat;

import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 座位列表查询请求DTO
 */
@Data
@NoArgsConstructor
public class SeatListQueryDTO {
    /**
     * 页码，默认1
     */
    private Integer page = 1;

    /**
     * 每页数量，默认20
     */
    private Integer size = 20;

    /**
     * 状态筛选：IDLE(空闲), OCCUPIED(占用), FAULT(故障), OFFLINE(离线)
     */
    private String status;

    /**
     * 区域筛选
     */
    private String area;
}