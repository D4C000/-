package com.netbar.admin.vo.recharge;

import com.netbar.admin.entity.enums.PaymentMethodEnum;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 充值记录VO
 * 用于充值记录的展示，包含会员名称等关联信息
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class RechargeVO {
    private Long id;
    private Long memberId;
    private String memberName;
    private BigDecimal amount;
    private BigDecimal balanceBefore;
    private BigDecimal balanceAfter;
    private PaymentMethodEnum paymentMethod;
    private String operator;
    private String remark;
    private LocalDateTime createTime;
}







