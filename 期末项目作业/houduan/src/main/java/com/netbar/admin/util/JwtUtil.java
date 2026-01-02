package com.netbar.admin.util;

import io.jsonwebtoken.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.Map;
import java.util.UUID;

/**
 * 最终纯净版JWT工具类 【无任何JwtProperties依赖、无任何注入、绝对无空指针】
 * 生成Token/校验Token/解析Token 全部正常，过期时间24小时，适配你的接口文档
 */
@Slf4j
@Component
public class JwtUtil {
    // ============ 全部写死常量，永不空指针 ============
    private static final String JWT_SECRET = "abcdefghijklmnopqrstuvwxyz1234567890abcdef";
    private static final Long JWT_EXPIRE_TIME = 24 * 60 * 60 * 1000L; // 24小时 毫秒值
    private static final String TOKEN_PREFIX = "Bearer ";

    /**
     * 生成加密密钥
     */
    private SecretKey createSecretKey() {
        return new SecretKeySpec(JWT_SECRET.getBytes(StandardCharsets.UTF_8), SignatureAlgorithm.HS256.getJcaName());
    }

    /**
     * 生成JWT令牌 【你的Controller里调用的就是这个方法名 generateToken，完美匹配】
     */
    public String generateToken(Map<String, Object> claims) {
        long nowTime = System.currentTimeMillis();
        return Jwts.builder()
                .setClaims(claims)
                .setId(UUID.randomUUID().toString())
                .setIssuedAt(new Date(nowTime))
                .setExpiration(new Date(nowTime + JWT_EXPIRE_TIME))
                .signWith(SignatureAlgorithm.HS256, createSecretKey())
                .compact();
    }

    /**
     * 从请求头中提取token（去掉Bearer前缀）
     */
    public String getTokenFromHeader(String headerValue) {
        if (headerValue == null || !headerValue.startsWith(TOKEN_PREFIX)) {
            return null;
        }
        return headerValue.substring(TOKEN_PREFIX.length()).trim();
    }

    /**
     * 校验token是否有效（过期/篡改/格式错误 都返回false）
     */
    public boolean checkToken(String token) {
        if (token == null || token.trim().isEmpty()) {
            return false;
        }
        try {
            Jwts.parser().setSigningKey(createSecretKey()).parseClaimsJws(token);
            return true;
        } catch (ExpiredJwtException e) {
            log.error("JWT令牌已过期");
        } catch (SignatureException e) {
            log.error("JWT签名错误，令牌被篡改");
        } catch (MalformedJwtException e) {
            log.error("JWT格式错误");
        } catch (Exception e) {
            log.error("JWT校验失败");
        }
        return false;
    }

    /**
     * 解析token，获取载荷数据
     */
    public Claims parseToken(String token) {
        return Jwts.parser()
                .setSigningKey(createSecretKey())
                .parseClaimsJws(token)
                .getBody();
    }
}