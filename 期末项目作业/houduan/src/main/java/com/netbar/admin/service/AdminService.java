package com.netbar.admin.service;

import com.netbar.admin.dto.AdminLoginRequestDTO;
import com.netbar.admin.dto.member.MemberRegisterRequestDTO;
import com.netbar.admin.entity.Admin;
import com.netbar.admin.vo.member.MemberRegisterVO;
import org.springframework.stereotype.Service;

@Service
public interface AdminService {
    Admin login(AdminLoginRequestDTO request);

    MemberRegisterVO register(MemberRegisterRequestDTO request);
}
