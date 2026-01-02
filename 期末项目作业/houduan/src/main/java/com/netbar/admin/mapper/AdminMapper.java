package com.netbar.admin.mapper;

import com.netbar.admin.entity.Admin;
import com.netbar.admin.entity.Member;
import com.netbar.admin.vo.member.MemberRegisterVO;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface AdminMapper {
    @Select("select id, username, password, role, create_time as createTime, last_login_time as lastLoginTime from admin where username = #{username}")
    Admin selectByUsername(String username);
        @Insert("insert into member (username, password, phone, real_name, id_card, balance, status, register_time,last_login_time) " +
                "values (#{username}, #{password}, #{phone}, #{realName}, #{idCard}, #{balance}, #{status}, #{registerTime},#{lastLoginTime})")
        void register(Member request);
    }
