package com.netbar.admin.vo.member;

import com.netbar.admin.entity.enums.MemberStatusEnum;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 会员列表项VO
 * 用于会员列表查询，不包含敏感信息如密码、身份证号
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class MemberListItemVO {
    private Long id;
    private String username;
    private String phone;
    private String realName;
    private BigDecimal balance;
    private MemberStatusEnum status;
    private LocalDateTime registerTime;
    private LocalDateTime lastLoginTime;
}







