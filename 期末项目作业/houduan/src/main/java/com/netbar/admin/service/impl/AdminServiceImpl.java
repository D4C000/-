package com.netbar.admin.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.netbar.admin.dto.AdminLoginRequestDTO;
import com.netbar.admin.dto.member.MemberListQueryDTO;
import com.netbar.admin.dto.member.MemberRegisterRequestDTO;
import com.netbar.admin.dto.member.MemberUpdateRequestDTO;
import com.netbar.admin.entity.Admin;
import com.netbar.admin.entity.Member;
import com.netbar.admin.entity.enums.MemberStatusEnum;
import com.netbar.admin.mapper.AdminMapper;
import com.netbar.admin.service.AdminService;
import com.netbar.admin.vo.common.PageVO;
import com.netbar.admin.vo.member.MemberRegisterVO;
import com.netbar.admin.vo.member.MemberVO;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class AdminServiceImpl implements AdminService {
    @Autowired
    private AdminMapper adminMapper;
    public Admin login(AdminLoginRequestDTO request) {
    Admin admin =adminMapper.selectByUsername(request.getUsername());
    if (admin == null || !admin.getPassword().equals(request.getPassword())) {
        return null;
    }
        return admin;
    }

    public MemberRegisterVO register(MemberRegisterRequestDTO request) {
        Member member = new Member();
        // 将DTO转换为实体
        BeanUtils.copyProperties(request, member);
        BigDecimal initialBalance = request.getInitialBalance();
        // 如果前端传了初始余额，就用传的值；没传就默认0.00
        member.setBalance(initialBalance == null ? new BigDecimal("0.00") : initialBalance);
        member.setStatus(MemberStatusEnum.ACTIVE);
        member.setRegisterTime(LocalDateTime.now());
        member.setLastLoginTime(LocalDateTime.now());
        adminMapper.register(member);
        return new MemberRegisterVO(member.getId(), member.getUsername(), member.getPhone(), member.getRealName(), member.getBalance(), member.getStatus(), member.getRegisterTime());
    }

    public PageVO page(MemberListQueryDTO query) {

        PageHelper.startPage(query.getPage(), query.getSize());
        Page<Member> page = adminMapper.page(query);
        long total = page.getTotal();
        List< Member> list = page.getResult();

        return new PageVO(total, query.getPage(), query.getSize(), list);
    }

    public MemberVO find(Long memberId) {
        Member member = adminMapper.find(memberId);
        if (member != null) {
            return new MemberVO(member.getId(), member.getUsername(), member.getPhone(), member.getRealName(), member.getIdCard(), member.getBalance(), member.getStatus(), member.getRegisterTime(), member.getLastLoginTime(), member.getTotalRecharge(), member.getTotalConsume());
        }
        return null;
    }

    public void update(Long memberId, MemberUpdateRequestDTO request) {
        Member member = new Member();
        member.setId(memberId);
        member.setPhone(request.getPhone());
        member.setRealName(request.getRealName());
        member.setStatus(MemberStatusEnum.valueOf(request.getStatus()));
        adminMapper.update(member);
    }

    public void delete(Long memberId) {
        adminMapper.delete(memberId);
    }
}
