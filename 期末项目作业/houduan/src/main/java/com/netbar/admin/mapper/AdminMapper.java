package com.netbar.admin.mapper;

import com.github.pagehelper.Page;
import com.netbar.admin.dto.member.MemberListQueryDTO;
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

    Page<Member> page(MemberListQueryDTO query);

    @Select("select id, username, phone, real_name, id_card, balance, status, register_time as registerTime, last_login_time as lastLoginTime, total_recharge as totalRecharge, total_consume as totalConsume from member where id = #{memberId}")
    Member find(Long memberId);

    @org.apache.ibatis.annotations.Update("update member set phone = #{phone}, real_name = #{realName}, status = #{status} where id = #{id}")
    void update(Member member);

    @org.apache.ibatis.annotations.Update("update member set status = #{status} where id = #{id}")
    void updateStatus(Member member);

    @org.apache.ibatis.annotations.Delete("delete from member where id = #{memberId}")
    void delete(Long memberId);

    /**
     * 更新会员余额和累计充值
     */
    @org.apache.ibatis.annotations.Update("UPDATE member SET balance = #{balance}, total_recharge = #{totalRecharge}, total_consume = #{totalConsume} WHERE id = #{id}")
    void updateMemberBalance(Member member);
}
