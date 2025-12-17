package com.hrm.util;

import lombok.Data;
import java.io.Serializable;

/**
 * 统一返回结果封装
 */
@Data
public class Result<T> implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    // 状态码
    private Integer code;
    
    // 消息
    private String message;
    
    // 数据
    private T data;
    
    // 时间戳
    private Long timestamp;
    
    // 成功状态码
    public static final Integer SUCCESS_CODE = 200;
    
    // 失败状态码
    public static final Integer ERROR_CODE = 500;
    
    // 未认证状态码
    public static final Integer UNAUTHORIZED_CODE = 401;
    
    // 权限不足状态码
    public static final Integer FORBIDDEN_CODE = 403;
    
    // 资源不存在状态码
    public static final Integer NOT_FOUND_CODE = 404;
    
    public Result() {
        this.timestamp = System.currentTimeMillis();
    }
    
    public Result(Integer code, String message, T data) {
        this.code = code;
        this.message = message;
        this.data = data;
        this.timestamp = System.currentTimeMillis();
    }
    
    // 成功结果
    public static <T> Result<T> success() {
        return new Result<>(SUCCESS_CODE, "操作成功", null);
    }
    
    public static <T> Result<T> success(T data) {
        return new Result<>(SUCCESS_CODE, "操作成功", data);
    }
    
    public static <T> Result<T> success(String message, T data) {
        return new Result<>(SUCCESS_CODE, message, data);
    }
    
    // 失败结果
    public static <T> Result<T> error() {
        return new Result<>(ERROR_CODE, "操作失败", null);
    }
    
    public static <T> Result<T> error(String message) {
        return new Result<>(ERROR_CODE, message, null);
    }
    
    public static <T> Result<T> error(Integer code, String message) {
        return new Result<>(code, message, null);
    }
    
    public static <T> Result<T> error(Integer code, String message, T data) {
        return new Result<>(code, message, data);
    }
    
    // 未认证
    public static <T> Result<T> unauthorized() {
        return new Result<>(UNAUTHORIZED_CODE, "未认证或登录已过期", null);
    }
    
    public static <T> Result<T> unauthorized(String message) {
        return new Result<>(UNAUTHORIZED_CODE, message, null);
    }
    
    // 权限不足
    public static <T> Result<T> forbidden() {
        return new Result<>(FORBIDDEN_CODE, "权限不足", null);
    }
    
    public static <T> Result<T> forbidden(String message) {
        return new Result<>(FORBIDDEN_CODE, message, null);
    }
    
    // 资源不存在
    public static <T> Result<T> notFound() {
        return new Result<>(NOT_FOUND_CODE, "资源不存在", null);
    }
    
    public static <T> Result<T> notFound(String message) {
        return new Result<>(NOT_FOUND_CODE, message, null);
    }
    
    // 参数验证失败
    public static <T> Result<T> validateFailed() {
        return new Result<>(400, "参数验证失败", null);
    }
    
    public static <T> Result<T> validateFailed(String message) {
        return new Result<>(400, message, null);
    }
    
    // 链式调用方法
    public Result<T> code(Integer code) {
        this.code = code;
        return this;
    }
    
    public Result<T> message(String message) {
        this.message = message;
        return this;
    }
    
    public Result<T> data(T data) {
        this.data = data;
        return this;
    }
    
    // 判断是否成功
    public boolean isSuccess() {
        return SUCCESS_CODE.equals(this.code);
    }
    
    public boolean isError() {
        return !isSuccess();
    }
}