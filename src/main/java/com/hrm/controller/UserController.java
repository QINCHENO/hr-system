package com.hrm.controller;

import com.hrm.entity.User;
import com.hrm.service.UserService;
import com.hrm.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/user")
@PreAuthorize("hasRole('BOSS') or hasRole('HR')")
public class UserController {
    
    @Autowired
    private UserService userService;
    
    /**
     * 添加用户
     */
    @PostMapping("/add")
    @PreAuthorize("hasRole('BOSS')")
    public Result addUser(@RequestBody User user) {
        try {
            boolean success = userService.addUser(user);
            return success ? Result.success("用户添加成功") : Result.error("添加失败");
        } catch (Exception e) {
            return Result.error("系统错误: " + e.getMessage());
        }
    }
    
    /**
     * 更新用户
     */
    @PutMapping("/update")
    public Result updateUser(@RequestBody User user) {
        try {
            boolean success = userService.updateUser(user);
            return success ? Result.success("用户更新成功") : Result.error("更新失败");
        } catch (Exception e) {
            return Result.error("系统错误: " + e.getMessage());
        }
    }
    
    /**
     * 删除用户
     */
    @DeleteMapping("/delete/{userId}")
    @PreAuthorize("hasRole('BOSS')")
    public Result deleteUser(@PathVariable String userId) {
        try {
            boolean success = userService.deleteUser(userId);
            return success ? Result.success("用户删除成功") : Result.error("删除失败");
        } catch (Exception e) {
            return Result.error("系统错误: " + e.getMessage());
        }
    }
    
    /**
     * 获取用户详情
     */
    @GetMapping("/detail/{userId}")
    public Result getUserDetail(@PathVariable String userId) {
        try {
            User user = userService.getUserById(userId);
            if (user == null) {
                return Result.error("用户不存在");
            }
            // 隐藏密码
            user.setPassword(null);
            return Result.success(user);
        } catch (Exception e) {
            return Result.error("获取用户详情失败: " + e.getMessage());
        }
    }
    
    /**
     * 获取所有用户
     */
    @GetMapping("/list")
    public Result getAllUsers() {
        try {
            List<User> users = userService.getAllUsers();
            // 隐藏所有用户的密码
            users.forEach(user -> user.setPassword(null));
            return Result.success(users);
        } catch (Exception e) {
            return Result.error("获取用户列表失败: " + e.getMessage());
        }
    }
    
    /**
     * 根据角色获取用户
     */
    @GetMapping("/by-role/{roleId}")
    public Result getUsersByRole(@PathVariable String roleId) {
        try {
            List<User> users = userService.getUsersByRole(roleId);
            users.forEach(user -> user.setPassword(null));
            return Result.success(users);
        } catch (Exception e) {
            return Result.error("查询失败: " + e.getMessage());
        }
    }
    
    /**
     * 根据机构获取用户
     */
    @GetMapping("/by-org/{orgId}")
    public Result getUsersByOrg(@PathVariable String orgId) {
        try {
            List<User> users = userService.getUsersByOrg(orgId);
            users.forEach(user -> user.setPassword(null));
            return Result.success(users);
        } catch (Exception e) {
            return Result.error("查询失败: " + e.getMessage());
        }
    }
    
    /**
     * 搜索用户
     */
    @GetMapping("/search")
    public Result searchUsers(@RequestParam String keyword) {
        try {
            List<User> users = userService.searchUsers(keyword);
            users.forEach(user -> user.setPassword(null));
            return Result.success(users);
        } catch (Exception e) {
            return Result.error("搜索失败: " + e.getMessage());
        }
    }
    
    /**
     * 重置用户密码
     */
    @PostMapping("/reset-password/{userId}")
    @PreAuthorize("hasRole('BOSS')")
    public Result resetPassword(@PathVariable String userId) {
        try {
            boolean success = userService.resetPassword(userId);
            return success ? Result.success("密码重置成功") : Result.error("重置失败");
        } catch (Exception e) {
            return Result.error("系统错误: " + e.getMessage());
        }
    }
    
    /**
     * 启用/禁用用户
     */
    @PostMapping("/toggle-status/{userId}")
    @PreAuthorize("hasRole('BOSS')")
    public Result toggleUserStatus(@PathVariable String userId,
                                  @RequestParam boolean enabled) {
        try {
            boolean success = userService.toggleUserStatus(userId, enabled);
            String message = enabled ? "用户启用成功" : "用户禁用成功";
            return success ? Result.success(message) : Result.error("操作失败");
        } catch (Exception e) {
            return Result.error("系统错误: " + e.getMessage());
        }
    }
}