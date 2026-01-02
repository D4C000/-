package com.netbar.admin.controller;
import com.netbar.admin.config.JwtProperties;
import com.netbar.admin.dto.AdminLoginRequestDTO;
import com.netbar.admin.dto.member.MemberRegisterRequestDTO;
import com.netbar.admin.entity.Admin;
import com.netbar.admin.service.AdminService;
import com.netbar.admin.util.JwtUtil;
import com.netbar.admin.vo.admin.AdminInfoVO;
import com.netbar.admin.vo.admin.AdminLoginVO;
import com.netbar.admin.vo.common.ResultVO;
import com.netbar.admin.vo.member.MemberRegisterVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

import static com.netbar.admin.vo.common.ResultVO.success;

@RestController
@RequestMapping("/api/admin")

public class AdminController {
    @Autowired
    private AdminService adminService;
    @Autowired
    private JwtProperties jwtProperties;
    @Autowired
    private JwtUtil jwtUtil;
    @PostMapping("/auth/login")
    public ResultVO<AdminLoginVO> login(@RequestBody AdminLoginRequestDTO request) {
        //登录
        Admin admin = adminService.login(request);
        //生成 Token
        Map<String, Object> claims = new HashMap<>();
        claims.put("id", admin.getId());//用户ID
        String token = jwtUtil.generateToken(claims);
        AdminInfoVO adminInfoVO = new AdminInfoVO();
        adminInfoVO.setId(admin.getId());
        adminInfoVO.setUsername(admin.getUsername());
        adminInfoVO.setRole(admin.getRole());
        adminInfoVO.setLoginTime(admin.getCreateTime()); // 实体类createTime 对应 VO的loginTime
        adminInfoVO.setLastLoginTime(admin.getLastLoginTime());
        AdminLoginVO adminLoginVO = new AdminLoginVO(token, adminInfoVO);
        return ResultVO.success(adminLoginVO);
    }
    @PostMapping("/members/register")
    public ResultVO register( @RequestBody MemberRegisterRequestDTO  request){
        MemberRegisterVO memberRegisterVO = adminService.register(request);
        return success(memberRegisterVO);
    }
}
