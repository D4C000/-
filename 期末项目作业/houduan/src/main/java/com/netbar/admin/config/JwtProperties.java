
package com.netbar.admin.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * JWT配置类，读取application.yml中的jwt配置
 */
@Data
@Component
@ConfigurationProperties(prefix = "jwt") // 对应配置文件中的jwt前缀
public class JwtProperties {
    /**
     * 密钥（必须足够复杂，生产环境建议32位以上随机字符串）
     */
    private String secretKey;

    /**
     * Token过期时间（单位：分钟）
     */
    private Long expireMinutes;

    /**
     * Token请求头名称（默认：Authorization）
     */
    private String header = "Authorization";

    /**
     * Token前缀（默认：Bearer ）
     */
    private String tokenPrefix = "Bearer ";
}