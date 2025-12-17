package com.hrm.util;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 安全工具类
 */
public class SecurityUtil {
    
    /**
     * 获取当前登录用户
     */
    public static UserDetails getCurrentUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication != null && authentication.isAuthenticated()) {
            Object principal = authentication.getPrincipal();
            if (principal instanceof UserDetails) {
                return (UserDetails) principal;
            }
        }
        return null;
    }
    
    /**
     * 获取当前登录用户名
     */
    public static String getCurrentUsername() {
        UserDetails user = getCurrentUser();
        return user != null ? user.getUsername() : null;
    }
    
    /**
     * 获取当前用户权限列表
     */
    public static List<String> getCurrentUserAuthorities() {
        UserDetails user = getCurrentUser();
        if (user != null) {
            return user.getAuthorities().stream()
                    .map(GrantedAuthority::getAuthority)
                    .collect(Collectors.toList());
        }
        return List.of();
    }
    
    /**
     * 检查当前用户是否拥有指定角色
     */
    public static boolean hasRole(String role) {
        List<String> authorities = getCurrentUserAuthorities();
        return authorities.contains(role);
    }
    
    /**
     * 检查当前用户是否拥有任一指定角色
     */
    public static boolean hasAnyRole(String... roles) {
        List<String> authorities = getCurrentUserAuthorities();
        for (String role : roles) {
            if (authorities.contains(role)) {
                return true;
            }
        }
        return false;
    }
    
    /**
     * 检查当前用户是否拥有所有指定角色
     */
    public static boolean hasAllRoles(String... roles) {
        List<String> authorities = getCurrentUserAuthorities();
        for (String role : roles) {
            if (!authorities.contains(role)) {
                return false;
            }
        }
        return true;
    }
    
    /**
     * 检查当前用户是否是老板
     */
    public static boolean isBoss() {
        return hasRole(Constants.ROLE_BOSS);
    }
    
    /**
     * 检查当前用户是否是人资部
     */
    public static boolean isHR() {
        return hasRole(Constants.ROLE_HR);
    }
    
    /**
     * 检查当前用户是否是财务部
     */
    public static boolean isFinance() {
        return hasRole(Constants.ROLE_FINANCE);
    }
    
    /**
     * 检查当前用户是否是员工
     */
    public static boolean isEmployee() {
        return hasRole(Constants.ROLE_EMPLOYEE);
    }
    
    /**
     * 检查是否有权限访问资源
     */
    public static boolean hasPermission(String permission) {
        // TODO: 实现权限检查逻辑
        return true;
    }
    
    /**
     * 获取当前用户的真实姓名
     */
    public static String getCurrentUserRealName() {
        // TODO: 从数据库获取真实姓名
        return getCurrentUsername();
    }
    
    /**
     * 记录操作日志
     */
    public static void logOperation(String operation, String details) {
        String username = getCurrentUsername();
        String timestamp = DateUtil.getCurrentDateTime();
        System.out.printf("[%s] %s 执行了操作: %s - %s%n", 
            timestamp, username, operation, details);
    }
    
    /**
     * 验证CSRF Token（简单实现）
     */
    public static boolean validateCsrfToken(String token) {
        // TODO: 实现CSRF Token验证
        return true;
    }
}