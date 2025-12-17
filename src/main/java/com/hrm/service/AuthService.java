package com.hrm.service;

import com.hrm.entity.User;
import org.springframework.security.core.userdetails.UserDetailsService;

public interface AuthService extends UserDetailsService {
    
    /**
     * 用户登录
     */
    User login(String username, String password);
    
    /**
     * 根据用户名获取用户
     */
    User getUserByUsername(String username);
    
    /**
     * 修改密码
     */
    boolean changePassword(String username, String oldPassword, String newPassword);
    
    /**
     * 生成JWT Token
     */
    String generateToken(User user);
    
    /**
     * 验证Token
     */
    boolean validateToken(String token);
    
    /**
     * 获取当前登录用户
     */
    User getCurrentUser();
}