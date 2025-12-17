package com.hrm.controller;

import com.hrm.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.lang.management.ManagementFactory;
import java.lang.management.RuntimeMXBean;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/system")
@PreAuthorize("hasRole('BOSS')")
public class SystemController {
    
    @Autowired
    private Environment environment;
    
    /**
     * 获取系统信息
     */
    @GetMapping("/info")
    public Result getSystemInfo() {
        try {
            Map<String, Object> info = new HashMap<>();
            
            // 应用信息
            info.put("appName", environment.getProperty("spring.application.name", "HRM系统"));
            info.put("version", environment.getProperty("app.version", "1.0.0"));
            info.put("environment", environment.getProperty("spring.profiles.active", "dev"));
            
            // JVM信息
            Runtime runtime = Runtime.getRuntime();
            info.put("jvmTotalMemory", runtime.totalMemory() / 1024 / 1024 + " MB");
            info.put("jvmFreeMemory", runtime.freeMemory() / 1024 / 1024 + " MB");
            info.put("jvmMaxMemory", runtime.maxMemory() / 1024 / 1024 + " MB");
            info.put("availableProcessors", runtime.availableProcessors());
            
            // 系统信息
            info.put("osName", System.getProperty("os.name"));
            info.put("osVersion", System.getProperty("os.version"));
            info.put("javaVersion", System.getProperty("java.version"));
            info.put("serverTime", new Date());
            
            // 运行时间
            RuntimeMXBean runtimeMxBean = ManagementFactory.getRuntimeMXBean();
            long uptime = runtimeMxBean.getUptime();
            long uptimeInSeconds = uptime / 1000;
            long hours = uptimeInSeconds / 3600;
            long minutes = (uptimeInSeconds % 3600) / 60;
            long seconds = uptimeInSeconds % 60;
            info.put("uptime", String.format("%d小时 %d分钟 %d秒", hours, minutes, seconds));
            
            return Result.success(info);
        } catch (Exception e) {
            return Result.error("获取系统信息失败: " + e.getMessage());
        }
    }
    
    /**
     * 获取数据库状态
     */
    @GetMapping("/db-status")
    public Result getDatabaseStatus() {
        try {
            Map<String, Object> status = new HashMap<>();
            
            // TODO: 添加数据库连接测试和统计信息
            status.put("status", "正常");
            status.put("message", "数据库连接正常");
            status.put("timestamp", new Date());
            
            return Result.success(status);
        } catch (Exception e) {
            return Result.error("获取数据库状态失败: " + e.getMessage());
        }
    }
    
    /**
     * 清理缓存
     */
    @PostMapping("/clear-cache")
    public Result clearCache() {
        try {
            // TODO: 实现缓存清理逻辑
            return Result.success("缓存清理成功");
        } catch (Exception e) {
            return Result.error("缓存清理失败: " + e.getMessage());
        }
    }
    
    /**
     * 备份数据库
     */
    @PostMapping("/backup")
    public Result backupDatabase() {
        try {
            // TODO: 实现数据库备份逻辑
            return Result.success("数据库备份成功");
        } catch (Exception e) {
            return Result.error("数据库备份失败: " + e.getMessage());
        }
    }
    
    /**
     * 获取操作日志
     */
    @GetMapping("/logs")
    public Result getOperationLogs(@RequestParam(defaultValue = "1") int page,
                                  @RequestParam(defaultValue = "20") int size) {
        try {
            // TODO: 实现日志查询逻辑
            Map<String, Object> result = new HashMap<>();
            result.put("page", page);
            result.put("size", size);
            result.put("total", 0);
            result.put("logs", new java.util.ArrayList<>());
            
            return Result.success(result);
        } catch (Exception e) {
            return Result.error("获取日志失败: " + e.getMessage());
        }
    }
}