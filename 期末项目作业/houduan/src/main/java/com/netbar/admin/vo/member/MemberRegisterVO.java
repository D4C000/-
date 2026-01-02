package com.netbar.admin.vo.member;

import com.netbar.admin.entity.enums.MemberStatusEnum;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 会员注册响应VO
 * 用于会员注册成功后返回的信息
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class MemberRegisterVO {
    private Long id;
    private String username;
    private String phone;
    private String realName;
    private BigDecimal balance;
    private MemberStatusEnum status;
    private LocalDateTime registerTime;
}







