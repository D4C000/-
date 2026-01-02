package com.netbar.admin.entity;

import com.netbar.admin.entity.enums.MemberStatusEnum;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 会员实体类
 * 
 * 注意：本实体类包含敏感信息（如password），不应直接序列化返回给前端
 * 应使用对应的VO类（如MemberVO、MemberListItemVO）进行数据返回
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Member {
    private Long id;

    private String username;
    
    /**
     * 密码（加密存储）
     * 警告：此字段不应出现在任何VO或响应中，必须使用VO类进行数据转换
     */
    private String password;
    
    private String phone;
    private String realName;
    private String idCard;

    /**
     * 余额，使用BigDecimal保证精度
     */
    private BigDecimal balance;
    
    private MemberStatusEnum status = MemberStatusEnum.ACTIVE;

    private LocalDateTime registerTime;
    private LocalDateTime lastLoginTime;

    /**
     * 累计充值总额
     */
    private BigDecimal totalRecharge;
    
    /**
     * 累计消费总额
     */
    private BigDecimal totalConsume;
}