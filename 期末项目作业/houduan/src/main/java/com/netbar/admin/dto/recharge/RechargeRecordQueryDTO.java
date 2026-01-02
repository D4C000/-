package com.netbar.admin.dto.recharge;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * 充值记录查询请求DTO
 */
@Data
@NoArgsConstructor
public class RechargeRecordQueryDTO {
    /**
     * 页码，默认1
     */
    private Integer page = 1;

    /**
     * 每页数量，默认10
     */
    private Integer size = 10;

    /**
     * 会员ID筛选
     */
    private Long memberId;

    /**
     * 开始时间
     */
    private LocalDateTime startTime;

    /**
     * 结束时间
     */
    private LocalDateTime endTime;

    /**
     * 支付方式筛选：CASH(现金), ALIPAY(支付宝), WECHAT(微信), BANK(银行卡)
     */
    private String paymentMethod;
}