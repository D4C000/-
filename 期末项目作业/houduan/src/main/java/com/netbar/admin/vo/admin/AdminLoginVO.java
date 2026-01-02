package com.netbar.admin.vo.admin;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 管理员登录响应VO
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AdminLoginVO {
    private String token;
    private AdminInfoVO adminInfo;
}







