package com.netbar.admin.vo.common;

import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 统一响应VO
 * 用于统一封装所有接口的响应数据
 * 
 * @param <T> 响应数据的类型
 */
@Data
@NoArgsConstructor
public class ResultVO<T> {
    /**
     * 响应状态码
     * 200: 成功
     * 400: 请求参数错误
     * 401: 未登录或Token过期
     * 403: 无权限访问
     * 404: 资源不存在
     * 500: 服务器内部错误
     */
    private Integer code;
    
    /**
     * 响应消息
     */
    private String message;
    
    /**
     * 响应数据
     */
    private T data;

    /**
     * 全参构造函数
     */
    public ResultVO(Integer code, String message, T data) {
        this.code = code;
        this.message = message;
        this.data = data;
    }

    /**
     * 成功响应（默认消息）
     * 
     * @param data 响应数据
     * @return ResultVO
     */
    public static <T> ResultVO<T> success(T data) {
        return new ResultVO<>(200, "操作成功", data);
    }

    /**
     * 成功响应（自定义消息）
     * 
     * @param message 响应消息
     * @param data 响应数据
     * @return ResultVO
     */
    public static <T> ResultVO<T> success(String message, T data) {
        return new ResultVO<>(200, message, data);
    }

    /**
     * 失败响应
     * 
     * @param code 错误码
     * @param message 错误消息
     * @return ResultVO
     */
    @SuppressWarnings("unchecked")
    public static <T> ResultVO<T> fail(Integer code, String message) {
        return (ResultVO<T>) new ResultVO<Object>(code, message, null);
    }
    
    /**
     * 失败响应（400错误码）
     * 
     * @param message 错误消息
     * @return ResultVO
     */
    @SuppressWarnings("unchecked")
    public static <T> ResultVO<T> fail(String message) {
        return (ResultVO<T>) new ResultVO<Object>(400, message, null);
    }
}
