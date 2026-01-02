package com.netbar.admin.vo.common;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * 分页响应VO
 * 用于封装分页查询的响应数据
 * 
 * @param <T> 列表元素类型
 */
@Data
@NoArgsConstructor
public class PageVO<T> {
    /**
     * 总记录数
     */
    private Long total;
    
    /**
     * 当前页码
     */
    private Integer page;
    
    /**
     * 每页数量
     */
    private Integer size;
    
    /**
     * 数据列表
     */
    private List<T> list;
    
    /**
     * 构造方法
     * 
     * @param total 总记录数
     * @param page 当前页码
     * @param size 每页数量
     * @param list 数据列表
     */
    public PageVO(Long total, Integer page, Integer size, List<T> list) {
        this.total = total;
        this.page = page;
        this.size = size;
        this.list = list;
    }
}

