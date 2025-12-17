package com.hrm.service;

import com.hrm.entity.User;
import org.springframework.security.core.userdetails.UserDetailsService;

import java.util.List;
import java.util.Map;

public interface UserService extends UserDetailsService {
    
    /**
     * 添加用户
     */
    boolean addUser(User user);
    
    /**
     * 更新用户
     */
    boolean updateUser(User user);
    
    /**
     * 删除用户
     */
    boolean deleteUser(String userId);
    
    /**
     * 根据ID获取用户
     */
    User getUserById(String userId);
    
    /**
     * 根据用户名获取用户
     */
    User getUserByUsername(String username);
    
    /**
     * 获取所有用户
     */
    List<User> getAllUsers();
    
    /**
     * 根据角色获取用户
     */
    List<User> getUsersByRole(String roleId);
    
    /**
     * 根据机构获取用户
     */
    List<User> getUsersByOrg(String orgId);
    
    /**
     * 搜索用户
     */
    List<User> searchUsers(String keyword);
    
    /**
     * 重置用户密码
     */
    boolean resetPassword(String userId);
    
    /**
     * 启用/禁用用户
     */
    boolean toggleUserStatus(String userId, boolean enabled);
    
    /**
     * 修改密码
     */
    boolean changePassword(String username, String oldPassword, String newPassword);
    
    /**
     * 更新个人信息
     */
    boolean updateProfile(String username, Map<String, Object> profileData);
    
    /**
     * 获取用户统计信息
     */
    Map<String, Object> getUserStatistics();
    
    /**
     * 检查用户名是否已存在
     */
    boolean isUsernameExists(String username);
}