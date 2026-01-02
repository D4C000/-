package com.netbar.admin.vo.admin;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * 管理员信息VO
 * 用于返回给前端的管理员信息，不包含敏感数据如密码
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AdminInfoVO {
    private Long id;
    private String username;
    private String role;
    private LocalDateTime loginTime;
    private LocalDateTime lastLoginTime;
}







