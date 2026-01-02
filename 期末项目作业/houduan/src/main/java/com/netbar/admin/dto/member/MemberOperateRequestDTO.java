package com.netbar.admin.dto.member;

import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 会员操作请求DTO（删除/冻结）
 */
@Data
@NoArgsConstructor
public class MemberOperateRequestDTO {
    /**
     * 操作类型，必填：FREEZE(冻结), DELETE(删除)
     */
    private String action;
}