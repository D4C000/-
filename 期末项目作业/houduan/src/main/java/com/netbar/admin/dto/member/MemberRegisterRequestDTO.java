package com.netbar.admin.dto.member;

import com.netbar.admin.entity.enums.MemberStatusEnum;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 会员注册请求DTO
 */
@Data
@NoArgsConstructor
public class MemberRegisterRequestDTO {
    /**
     * 用户名，必填，唯一
     */
    private String username;

    /**
     * 密码，必填，6-20位
     */
    private String password;

    /**
     * 手机号，必填，11位，唯一
     */
    private String phone;

    /**
     * 真实姓名
     */
    private String realName;

    /**
     * 身份证号
     */
    private String idCard;

    /**
     * 初始余额，默认0
     */
    private BigDecimal initialBalance;
}