package com.attendance.util;

import lombok.Data;

/**
 * 统一响应结果封装类
 * @author 汪增轩
 * @param <T> 数据类型
 */
@Data
public class Result<T> {
    
    /** 状态码 */
    private Integer code;
    
    /** 提示信息 */
    private String msg;
    
    /** 返回数据 */
    private T data;
    
    /** 总记录数（分页用） */
    private Long total;
    
    public Result() {}
    
    public Result(Integer code, String msg) {
        this.code = code;
        this.msg = msg;
    }
    
    public Result(Integer code, String msg, T data) {
        this.code = code;
        this.msg = msg;
        this.data = data;
    }
    
    /**
     * 成功响应（无数据）
     */
    public static <T> Result<T> success() {
        return new Result<>(200, "操作成功");
    }
    
    /**
     * 成功响应（带数据）
     */
    public static <T> Result<T> success(T data) {
        return new Result<>(200, "操作成功", data);
    }
    
    /**
     * 成功响应（带数据和总数）
     */
    public static <T> Result<T> success(T data, Long total) {
        Result<T> result = new Result<>(200, "操作成功", data);
        result.setTotal(total);
        return result;
    }
    
    /**
     * 成功响应（自定义消息）
     */
    public static <T> Result<T> success(String msg, T data) {
        return new Result<>(200, msg, data);
    }
    
    /**
     * 失败响应
     */
    public static <T> Result<T> error(String msg) {
        return new Result<>(500, msg);
    }
    
    /**
     * 失败响应（自定义状态码）
     */
    public static <T> Result<T> error(Integer code, String msg) {
        return new Result<>(code, msg);
    }
    
    /**
     * 未授权响应
     */
    public static <T> Result<T> unauthorized() {
        return new Result<>(401, "未登录或登录已过期");
    }
    
    /**
     * 禁止访问响应
     */
    public static <T> Result<T> forbidden() {
        return new Result<>(403, "没有权限访问");
    }
}
