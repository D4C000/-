package com.netbar.admin.vo.consumption;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * 消费统计VO
 * 用于消费统计数据展示
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ConsumptionStatisticsVO {
    /**
     * 总消费金额
     */
    private BigDecimal totalAmount;
    
    /**
     * 上机费用总额
     */
    private BigDecimal pcFeeAmount;
    
    /**
     * 点餐费用总额
     */
    private BigDecimal orderAmount;
    
    /**
     * 其他消费总额
     */
    private BigDecimal otherAmount;
    
    /**
     * 总消费次数
     */
    private Integer totalCount;
    
    /**
     * 消费会员数
     */
    private Integer memberCount;
}







