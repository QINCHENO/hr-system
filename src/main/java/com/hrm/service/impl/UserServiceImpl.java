package com.hrm.service.impl;

import com.hrm.entity.User;
import com.hrm.mapper.UserMapper;
import com.hrm.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = getUserByUsername(username);
        if (user == null) {
            throw new UsernameNotFoundException("用户不存在: " + username);
        }

        // 构建Spring Security的UserDetails对象
        return org.springframework.security.core.userdetails.User
                .withUsername(user.getUsername())
                .password(user.getPassword())
                .authorities("ROLE_" + user.getRole()) // 添加角色前缀
                .accountLocked(user.getStatus() != null && user.getStatus() == 0) // 状态为0表示禁用
                .build();
    }

    @Override
    @Transactional
    public boolean addUser(User user) {
        // 检查用户名是否已存在
        if (isUsernameExists(user.getUsername())) {
            return false;
        }

        // 加密密码（如果没有设置密码，设置默认密码）
        if (user.getPassword() == null || user.getPassword().trim().isEmpty()) {
            user.setPassword("123456"); // 默认密码
        }
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        // 设置默认值
        if (user.getStatus() == null) {
            user.setStatus(1); // 默认启用
        }
        if (user.getRole() == null) {
            user.setRole("USER"); // 默认角色
        }
        if (user.getCreateTime() == null) {
            user.setCreateTime(new Date());
        }
        if (user.getUpdateTime() == null) {
            user.setUpdateTime(new Date());
        }

        return userMapper.insert(user) > 0;
    }

    @Override
    @Transactional
    public boolean updateUser(User user) {
        // 如果要更新密码，需要先加密
        if (user.getPassword() != null && !user.getPassword().trim().isEmpty()) {
            user.setPassword(passwordEncoder.encode(user.getPassword()));
        }

        user.setUpdateTime(new Date());
        return userMapper.updateById(user) > 0;
    }

    @Override
    @Transactional
    public boolean deleteUser(String userId) {
        Long id = Long.parseLong(userId);
        return userMapper.deleteById(id) > 0;
    }

    @Override
    public User getUserById(String userId) {
        Long id = Long.parseLong(userId);
        return userMapper.selectById(id);
    }

    @Override
    public User getUserByUsername(String username) {
        return userMapper.findByUsername(username);
    }

    @Override
    public List<User> getAllUsers() {
        return userMapper.selectAll();
    }

    @Override
    public List<User> getUsersByRole(String roleId) {
        // 这里需要根据你的实际业务调整
        // 假设roleId就是角色名称，或者你需要一个根据角色查询的方法
        return userMapper.selectByRole(roleId);
    }

    @Override
    public List<User> getUsersByOrg(String orgId) {
        // 如果用户表中有机构字段，可以在这里实现
        // 假设你有一个根据机构查询的方法
        return userMapper.selectByOrgId(Long.parseLong(orgId));
    }

    @Override
    public List<User> searchUsers(String keyword) {
        // 搜索用户名、真实姓名、邮箱、电话
        return userMapper.searchUsers(keyword);
    }

    @Override
    @Transactional
    public boolean resetPassword(String userId) {
        User user = getUserById(userId);
        if (user == null) {
            return false;
        }

        // 重置为默认密码
        String defaultPassword = "123456";
        user.setPassword(passwordEncoder.encode(defaultPassword));
        user.setUpdateTime(new Date());

        return userMapper.updateById(user) > 0;
    }

    @Override
    @Transactional
    public boolean toggleUserStatus(String userId, boolean enabled) {
        User user = getUserById(userId);
        if (user == null) {
            return false;
        }

        user.setStatus(enabled ? 1 : 0);
        user.setUpdateTime(new Date());

        return userMapper.updateById(user) > 0;
    }

    @Override
    public boolean changePassword(String username, String oldPassword, String newPassword) {
        User user = getUserByUsername(username);
        if (user == null) {
            return false;
        }

        // 验证旧密码
        if (!passwordEncoder.matches(oldPassword, user.getPassword())) {
            return false;
        }

        // 更新密码
        user.setPassword(passwordEncoder.encode(newPassword));
        user.setUpdateTime(new Date());

        return userMapper.updateById(user) > 0;
    }

    @Override
    @Transactional
    public boolean updateProfile(String username, Map<String, Object> profileData) {
        User user = getUserByUsername(username);
        if (user == null) {
            return false;
        }

        // 更新个人信息
        if (profileData.containsKey("realName")) {
            user.setRealName((String) profileData.get("realName"));
        }
        if (profileData.containsKey("email")) {
            user.setEmail((String) profileData.get("email"));
        }
        if (profileData.containsKey("phone")) {
            user.setPhone((String) profileData.get("phone"));
        }
        if (profileData.containsKey("remark")) {
            user.setRemark((String) profileData.get("remark"));
        }

        user.setUpdateTime(new Date());
        return userMapper.updateById(user) > 0;
    }

    @Override
    public Map<String, Object> getUserStatistics() {
        Map<String, Object> stats = new HashMap<>();

        // 总用户数
        int totalUsers = userMapper.countAllUsers();
        stats.put("totalUsers", totalUsers);

        // 按角色统计
        Map<String, Integer> roleStats = userMapper.countUsersByRole();
        stats.put("roleStatistics", roleStats);

        // 按状态统计
        Map<String, Integer> statusStats = userMapper.countUsersByStatus();
        stats.put("statusStatistics", statusStats);

        // 今日新增用户（示例，需要根据实际业务调整）
        int todayNewUsers = userMapper.countTodayNewUsers();
        stats.put("todayNewUsers", todayNewUsers);

        return stats;
    }

    @Override
    public boolean isUsernameExists(String username) {
        return userMapper.findByUsername(username) != null;
    }
}