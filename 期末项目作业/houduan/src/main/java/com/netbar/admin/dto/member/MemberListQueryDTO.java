package com.netbar.admin.dto.member;

import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 会员列表查询请求DTO
 */
@Data
@NoArgsConstructor
public class MemberListQueryDTO {
    /**
     * 页码，默认1
     */
    private Integer page = 1;

    /**
     * 每页数量，默认10
     */
    private Integer size = 10;

    /**
     * 搜索关键词（用户名/手机号）
     */
    private String username;

    /**
     * 状态筛选：ACTIVE(正常), FROZEN(冻结), DELETED(删除)
     */
    private String status;
}