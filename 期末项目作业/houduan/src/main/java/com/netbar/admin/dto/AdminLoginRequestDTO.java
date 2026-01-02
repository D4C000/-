package com.netbar.admin.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 管理员登录请求DTO
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AdminLoginRequestDTO {
    /**
     * 用户名，必填
     */
    private String username;

    /**
     * 密码，必填
     */
    private String password;
}