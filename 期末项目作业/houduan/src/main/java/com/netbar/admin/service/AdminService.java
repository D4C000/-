package com.netbar.admin.service;

import com.netbar.admin.dto.AdminLoginRequestDTO;
import com.netbar.admin.dto.member.MemberListQueryDTO;
import com.netbar.admin.dto.member.MemberRegisterRequestDTO;
import com.netbar.admin.dto.member.MemberUpdateRequestDTO;
import com.netbar.admin.entity.Admin;
import com.netbar.admin.vo.common.PageVO;
import com.netbar.admin.vo.member.MemberListItemVO;
import com.netbar.admin.vo.member.MemberRegisterVO;
import com.netbar.admin.vo.member.MemberVO;
import org.springframework.stereotype.Service;

@Service
public interface AdminService {
    Admin login(AdminLoginRequestDTO request);

    MemberRegisterVO register(MemberRegisterRequestDTO request);

    PageVO<MemberListItemVO> page(MemberListQueryDTO query);

    MemberVO find(Long memberId);

    void update(Long memberId, MemberUpdateRequestDTO request);

    void delete(Long memberId, String action);
}
