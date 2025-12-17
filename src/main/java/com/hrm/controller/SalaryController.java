package com.hrm.controller;

import com.hrm.entity.SalaryStandard;
import com.hrm.entity.SalaryStdItem;
import com.hrm.service.SalaryService;
import com.hrm.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/salary")
public class SalaryController {
    
    @Autowired
    private SalaryService salaryService;
    
    /**
     * 创建薪酬标准
     */
    @PostMapping("/standard/create")
    public Result createSalaryStandard(@RequestBody SalaryStandard salaryStandard) {
        try {
            boolean success = salaryService.createSalaryStandard(salaryStandard);
            return success ? Result.success("薪酬标准创建成功") : Result.error("创建失败");
        } catch (Exception e) {
            return Result.error("系统错误: " + e.getMessage());
        }
    }
    
    /**
     * 更新薪酬标准
     */
    @PutMapping("/standard/update")
    public Result updateSalaryStandard(@RequestBody SalaryStandard salaryStandard) {
        try {
            boolean success = salaryService.updateSalaryStandard(salaryStandard);
            return success ? Result.success("薪酬标准更新成功") : Result.error("更新失败");
        } catch (Exception e) {
            return Result.error("系统错误: " + e.getMessage());
        }
    }
    
    /**
     * 删除薪酬标准
     */
    @DeleteMapping("/standard/delete/{stdId}")
    public Result deleteSalaryStandard(@PathVariable String stdId) {
        try {
            boolean success = salaryService.deleteSalaryStandard(stdId);
            return success ? Result.success("薪酬标准删除成功") : Result.error("删除失败");
        } catch (Exception e) {
            return Result.error("系统错误: " + e.getMessage());
        }
    }
    
    /**
     * 获取薪酬标准详情
     */
    @GetMapping("/standard/detail/{stdId}")
    public Result getSalaryStandardDetail(@PathVariable String stdId) {
        try {
            SalaryStandard standard = salaryService.getSalaryStandardById(stdId);
            if (standard == null) {
                return Result.error("薪酬标准不存在");
            }
            return Result.success(standard);
        } catch (Exception e) {
            return Result.error("获取详情失败: " + e.getMessage());
        }
    }
    
    /**
     * 获取待复核的薪酬标准
     */
    @GetMapping("/standard/pending")
    public Result getPendingSalaryStandards() {
        try {
            List<SalaryStandard> list = salaryService.getPendingSalaryStandards();
            return Result.success(list);
        } catch (Exception e) {
            return Result.error("查询失败: " + e.getMessage());
        }
    }
    
    /**
     * 复核薪酬标准
     */
    @PostMapping("/standard/review/{stdId}")
    public Result reviewSalaryStandard(@PathVariable String stdId,
                                      @RequestParam boolean approved,
                                      @RequestParam(required = false) String remark) {
        try {
            boolean success = salaryService.reviewSalaryStandard(stdId, approved, remark);
            String message = approved ? "薪酬标准复核通过" : "薪酬标准复核驳回";
            return success ? Result.success(message) : Result.error("复核失败");
        } catch (Exception e) {
            return Result.error("系统错误: " + e.getMessage());
        }
    }
    
    /**
     * 查询薪酬标准
     */
    @GetMapping("/standard/list")
    public Result listSalaryStandards(@RequestParam(required = false) String keyword,
                                     @RequestParam(required = false) String postId,
                                     @RequestParam(required = false) Integer status) {
        try {
            List<SalaryStandard> list = salaryService.listSalaryStandards(keyword, postId, status);
            return Result.success(list);
        } catch (Exception e) {
            return Result.error("查询失败: " + e.getMessage());
        }
    }
    
    /**
     * 设置薪酬标准明细项
     */
    @PostMapping("/standard/items/set")
    public Result setSalaryStandardItems(@RequestParam String stdId,
                                        @RequestBody List<SalaryStdItem> items) {
        try {
            boolean success = salaryService.setSalaryStandardItems(stdId, items);
            return success ? Result.success("明细项设置成功") : Result.error("设置失败");
        } catch (Exception e) {
            return Result.error("系统错误: " + e.getMessage());
        }
    }
    
    /**
     * 获取薪酬标准明细项
     */
    @GetMapping("/standard/items/{stdId}")
    public Result getSalaryStandardItems(@PathVariable String stdId) {
        try {
            List<SalaryStdItem> items = salaryService.getSalaryStandardItems(stdId);
            return Result.success(items);
        } catch (Exception e) {
            return Result.error("获取明细项失败: " + e.getMessage());
        }
    }
    
    /**
     * 岗位关联薪酬标准
     */
    @PostMapping("/standard/link-post")
    public Result linkPostToSalaryStandard(@RequestBody Map<String, Object> linkData) {
        try {
            String postId = (String) linkData.get("postId");
            Integer title = (Integer) linkData.get("title");
            String stdId = (String) linkData.get("stdId");
            
            boolean success = salaryService.linkPostToSalaryStandard(postId, title, stdId);
            return success ? Result.success("关联成功") : Result.error("关联失败");
        } catch (Exception e) {
            return Result.error("系统错误: " + e.getMessage());
        }
    }
    
    /**
     * 获取岗位的薪酬标准
     */
    @GetMapping("/standard/by-post/{postId}")
    public Result getSalaryStandardByPost(@PathVariable String postId,
                                         @RequestParam(required = false) Integer title) {
        try {
            List<SalaryStandard> list = salaryService.getSalaryStandardByPost(postId, title);
            return Result.success(list);
        } catch (Exception e) {
            return Result.error("查询失败: " + e.getMessage());
        }
    }
    
    /**
     * 计算员工薪资
     */
    @PostMapping("/calculate")
    public Result calculateSalary(@RequestBody Map<String, Object> data) {
        try {
            String archiveId = (String) data.get("archiveId");
            String month = (String) data.get("month"); // 格式：2025-01
            
            Map<String, Object> result = salaryService.calculateEmployeeSalary(archiveId, month);
            return Result.success(result);
        } catch (Exception e) {
            return Result.error("薪资计算失败: " + e.getMessage());
        }
    }
}