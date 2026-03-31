package com.netbar.admin.config;

import com.netbar.admin.util.JwtUtil;
import io.jsonwebtoken.Claims;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.PrintWriter;

@Slf4j
@Component
public class JwtTokenAdminInterceptor implements HandlerInterceptor {

    @Autowired
    private JwtUtil jwtUtil;

    // 写死常量，无任何依赖
    private static final String HEADER_NAME = "Authorization";
    private static final String TOKEN_PREFIX = "Bearer ";

    // 拦截器
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        String header = request.getHeader(HEADER_NAME);// 从请求头中获取Token
        String token = null;
        if (header != null && header.startsWith(TOKEN_PREFIX)) {
            token = header.substring(TOKEN_PREFIX.length()).trim();
        }

        if (token == null || !jwtUtil.checkToken(token)) {
            response.setContentType("application/json;charset=UTF-8");
            response.setCharacterEncoding("UTF-8");
            PrintWriter out = response.getWriter();
            out.write("{\"code\":401,\"message\":\"未登录或Token过期无效\",\"data\":null}");
            out.flush();
            out.close();
            return false;
        }

        Claims claims = jwtUtil.parseToken(token);
        request.setAttribute("adminId", claims.get("id"));
        request.setAttribute("adminName", claims.get("username"));
        return true;
    }
}