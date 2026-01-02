package com.netbar.admin.entity;

import com.netbar.admin.entity.enums.ConsumptionTypeEnum;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 消费记录实体类
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Consumption {
    private Long id;
    
    /**
     * 会员ID
     */
    private Long memberId;
    
    /**
     * 消费类型
     */
    private ConsumptionTypeEnum type;
    
    /**
     * 消费金额，使用BigDecimal保证精度
     */
    private BigDecimal amount;
    
    /**
     * 消费前余额
     */
    private BigDecimal balanceBefore;
    
    /**
     * 消费后余额
     */
    private BigDecimal balanceAfter;

    /**
     * 描述
     */
    private String description;
    
    /**
     * 关联ID（如session_id或order_id）
     */
    private Long relatedId;

    private LocalDateTime createTime;
}