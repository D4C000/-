package com.netbar.admin.vo.member;

import com.netbar.admin.entity.enums.MemberStatusEnum;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 会员详情VO
 * 用于会员详情查询，包含完整的会员信息
 * 注意：不包含密码等敏感信息
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class MemberVO {
    private Long id;
    private String username;
    private String phone;
    private String realName;
    private String idCard;
    private BigDecimal balance;
    private MemberStatusEnum status;
    private LocalDateTime registerTime;
    private LocalDateTime lastLoginTime;
    private BigDecimal totalRecharge;
    private BigDecimal totalConsume;
}







