package com.netbar.admin.dto.member;

import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 会员更新请求DTO
 */
@Data
@NoArgsConstructor
public class MemberUpdateRequestDTO {
    /**
     * 手机号
     */
    private String phone;

    /**
     * 真实姓名
     */
    private String realName;

    /**
     * 状态：ACTIVE(正常), FROZEN(冻结)
     */
    private String status;
}