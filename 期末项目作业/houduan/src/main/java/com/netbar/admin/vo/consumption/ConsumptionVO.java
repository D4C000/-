package com.netbar.admin.vo.consumption;

import com.netbar.admin.entity.enums.ConsumptionTypeEnum;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 消费记录VO
 * 用于消费记录的展示，包含会员名称等关联信息
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ConsumptionVO {
    private Long id;
    private Long memberId;
    private String memberName;
    private ConsumptionTypeEnum type;
    private BigDecimal amount;
    private BigDecimal balanceBefore;
    private BigDecimal balanceAfter;
    private String description;
    private Long relatedId;
    private LocalDateTime createTime;
}







