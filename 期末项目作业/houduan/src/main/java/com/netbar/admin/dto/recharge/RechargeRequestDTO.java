package com.netbar.admin.dto.recharge;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * 会员充值请求DTO
 */
@Data
@NoArgsConstructor
public class RechargeRequestDTO {
    /**
     * 会员ID，必填
     */
    private Long memberId;

    /**
     * 充值金额，必填，必须大于0
     */
    private BigDecimal amount;

    /**
     * 支付方式，必填：CASH(现金), ALIPAY(支付宝), WECHAT(微信), BANK(银行卡)
     */
    private String paymentMethod;

    /**
     * 备注
     */
    private String remark;
}