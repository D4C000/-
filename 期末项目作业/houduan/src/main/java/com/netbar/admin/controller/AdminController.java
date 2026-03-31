package com.netbar.admin.controller;
import com.netbar.admin.config.JwtProperties;
import com.netbar.admin.dto.AdminLoginRequestDTO;
import com.netbar.admin.dto.member.MemberListQueryDTO;
import com.netbar.admin.dto.member.MemberRegisterRequestDTO;
import com.netbar.admin.dto.member.MemberUpdateRequestDTO;
import com.netbar.admin.entity.Admin;
import com.netbar.admin.service.AdminService;
import com.netbar.admin.util.JwtUtil;
import com.netbar.admin.vo.admin.AdminInfoVO;
import com.netbar.admin.vo.admin.AdminLoginVO;
import com.netbar.admin.vo.common.PageVO;
import com.netbar.admin.vo.common.ResultVO;
import com.netbar.admin.vo.member.MemberRegisterVO;
import com.netbar.admin.vo.member.MemberVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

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
    /**
     * 会员注册
     */
    @PostMapping("/members/register")
    public ResultVO register( @RequestBody MemberRegisterRequestDTO  request){
        MemberRegisterVO memberRegisterVO = adminService.register(request);
        return success(memberRegisterVO);
    }
    /**
     * 会员列表查询
     */
    @GetMapping("/members")
    public ResultVO<PageVO> page(MemberListQueryDTO query){
        PageVO pageVO = adminService.page(query);
        return success(pageVO);
    }
    /**
     * 获取会员详情
     */
    @GetMapping("/members/{memberId}")
    public ResultVO<MemberVO> find (@PathVariable Long memberId){
        MemberVO memberVO = adminService.find(memberId);
        return success(memberVO);
    }
    /**
     * 更新会员信息
     */
    @PutMapping("/members/{memberId}")
    public ResultVO<Object> update(@PathVariable Long memberId, @RequestBody MemberUpdateRequestDTO request){
        adminService.update(memberId, request);
        String message = "更新成功";
        return success(message);
    }
    /**
     * 删除会员
     */
    @DeleteMapping("/members/{memberId}")
    public ResultVO<Object> delete(@PathVariable Long memberId, @RequestParam(required = false) String action){
        adminService.delete(memberId, action);
        String message = "操作成功";
        return success(message);
    }
}
