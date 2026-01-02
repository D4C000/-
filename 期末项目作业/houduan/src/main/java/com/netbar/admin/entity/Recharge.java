package com.netbar.admin.entity;

import com.netbar.admin.entity.enums.PaymentMethodEnum;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 充值记录实体类
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Recharge {
    private Long id;

    /**
     * 会员ID
     */
    private Long memberId;
    
    /**
     * 充值金额，使用BigDecimal保证精度
     */
    private BigDecimal amount;
    
    /**
     * 充值前余额
     */
    private BigDecimal balanceBefore;
    
    /**
     * 充值后余额
     */
    private BigDecimal balanceAfter;

    /**
     * 支付方式
     */
    private PaymentMethodEnum paymentMethod;
    
    /**
     * 操作员
     */
    private String operator;
    
    /**
     * 备注
     */
    private String remark;

    private LocalDateTime createTime;
}