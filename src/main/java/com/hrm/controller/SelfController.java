package com.hrm.controller;

import com.hrm.entity.User;
import com.hrm.service.UserService;
import com.hrm.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/self")
public class SelfController {
    
    @Autowired
    private UserService userService;
    
    /**
     * 获取个人信息
     */
    @GetMapping("/profile")
    public Result getProfile() {
        try {
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            String username = authentication.getName();
            
            User user = userService.getUserByUsername(username);
            if (user == null) {
                return Result.error("用户不存在");
            }
            
            // 隐藏密码
            user.setPassword(null);
            return Result.success(user);
        } catch (Exception e) {
            return Result.error("获取个人信息失败: " + e.getMessage());
        }
    }
    
    /**
     * 更新个人信息
     */
    @PutMapping("/profile")
    public Result updateProfile(@RequestBody Map<String, Object> profileData) {
        try {
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            String username = authentication.getName();
            
            boolean success = userService.updateProfile(username, profileData);
            return success ? Result.success("个人信息更新成功") : Result.error("更新失败");
        } catch (Exception e) {
            return Result.error("更新个人信息失败: " + e.getMessage());
        }
    }
    
    /**
     * 修改个人密码
     */
    @PostMapping("/change-password")
    public Result changePassword(@RequestBody Map<String, String> passwordData) {
        try {
            String oldPassword = passwordData.get("oldPassword");
            String newPassword = passwordData.get("newPassword");
            
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            String username = authentication.getName();
            
            boolean success = userService.changePassword(username, oldPassword, newPassword);
            return success ? Result.success("密码修改成功") : Result.error("密码修改失败");
        } catch (Exception e) {
            return Result.error("修改密码失败: " + e.getMessage());
        }
    }
    
    /**
     * 获取个人薪资信息
     */
    @GetMapping("/salary")
    public Result getPersonalSalary(@RequestParam(required = false) String startMonth,
                                   @RequestParam(required = false) String endMonth) {
        try {
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            String username = authentication.getName();
            
            // TODO: 实现获取个人薪资逻辑
            Map<String, Object> result = new HashMap<>();
            result.put("username", username);
            result.put("startMonth", startMonth);
            result.put("endMonth", endMonth);
            result.put("message", "薪资查询功能开发中");
            
            return Result.success(result);
        } catch (Exception e) {
            return Result.error("获取薪资信息失败: " + e.getMessage());
        }
    }
}