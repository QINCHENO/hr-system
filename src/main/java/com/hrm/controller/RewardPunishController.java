package com.hrm.controller;

import com.hrm.entity.RewardPunish;
import com.hrm.service.RewardPunishService;
import com.hrm.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/reward")
public class RewardPunishController {
    
    @Autowired
    private RewardPunishService rewardPunishService;
    
    /**
     * 创建奖惩记录
     */
    @PostMapping("/create")
    public Result createRewardPunish(@RequestBody RewardPunish rewardPunish) {
        try {
            boolean success = rewardPunishService.createRewardPunish(rewardPunish);
            return success ? Result.success("奖惩记录创建成功") : Result.error("创建失败");
        } catch (Exception e) {
            return Result.error("系统错误: " + e.getMessage());
        }
    }
    
    /**
     * 更新奖惩记录
     */
    @PutMapping("/update")
    public Result updateRewardPunish(@RequestBody RewardPunish rewardPunish) {
        try {
            boolean success = rewardPunishService.updateRewardPunish(rewardPunish);
            return success ? Result.success("奖惩记录更新成功") : Result.error("更新失败");
        } catch (Exception e) {
            return Result.error("系统错误: " + e.getMessage());
        }
    }
    
    /**
     * 删除奖惩记录
     */
    @DeleteMapping("/delete/{rpId}")
    public Result deleteRewardPunish(@PathVariable String rpId) {
        try {
            boolean success = rewardPunishService.deleteRewardPunish(rpId);
            return success ? Result.success("奖惩记录删除成功") : Result.error("删除失败");
        } catch (Exception e) {
            return Result.error("系统错误: " + e.getMessage());
        }
    }
    
    /**
     * 获取待审批的奖惩记录
     */
    @GetMapping("/pending")
    public Result getPendingRewardPunish() {
        try {
            List<RewardPunish> list = rewardPunishService.getPendingRewardPunish();
            return Result.success(list);
        } catch (Exception e) {
            return Result.error("查询失败: " + e.getMessage());
        }
    }
    
    /**
     * 审批奖惩记录
     */
    @PostMapping("/approve/{rpId}")
    public Result approveRewardPunish(@PathVariable String rpId,
                                     @RequestParam boolean approved,
                                     @RequestParam(required = false) String remark) {
        try {
            boolean success = rewardPunishService.approveRewardPunish(rpId, approved, remark);
            String message = approved ? "奖惩记录审批通过" : "奖惩记录审批驳回";
            return success ? Result.success(message) : Result.error("审批失败");
        } catch (Exception e) {
            return Result.error("系统错误: " + e.getMessage());
        }
    }
    
    /**
     * 查询员工奖惩记录
     */
    @GetMapping("/employee/{archiveId}")
    public Result getEmployeeRewardPunish(@PathVariable String archiveId,
                                         @RequestParam(required = false) String startDate,
                                         @RequestParam(required = false) String endDate) {
        try {
            List<RewardPunish> list = rewardPunishService.getEmployeeRewardPunish(archiveId, startDate, endDate);
            return Result.success(list);
        } catch (Exception e) {
            return Result.error("查询失败: " + e.getMessage());
        }
    }
    
    /**
     * 查询部门奖惩记录
     */
    @GetMapping("/department/{orgId}")
    public Result getDepartmentRewardPunish(@PathVariable String orgId,
                                           @RequestParam(required = false) String startDate,
                                           @RequestParam(required = false) String endDate) {
        try {
            List<RewardPunish> list = rewardPunishService.getDepartmentRewardPunish(orgId, startDate, endDate);
            return Result.success(list);
        } catch (Exception e) {
            return Result.error("查询失败: " + e.getMessage());
        }
    }
    
    /**
     * 查询所有奖惩记录
     */
    @GetMapping("/list")
    public Result listRewardPunish(@RequestParam(required = false) Integer type,
                                  @RequestParam(required = false) Integer status,
                                  @RequestParam(required = false) String startDate,
                                  @RequestParam(required = false) String endDate) {
        try {
            List<RewardPunish> list = rewardPunishService.listRewardPunish(type, status, startDate, endDate);
            return Result.success(list);
        } catch (Exception e) {
            return Result.error("查询失败: " + e.getMessage());
        }
    }
    
    /**
     * 获取奖惩统计
     */
    @GetMapping("/statistics")
    public Result getRewardPunishStatistics(@RequestParam(required = false) String startDate,
                                           @RequestParam(required = false) String endDate) {
        try {
            Map<String, Object> stats = rewardPunishService.getStatistics(startDate, endDate);
            return Result.success(stats);
        } catch (Exception e) {
            return Result.error("统计失败: " + e.getMessage());
        }
    }
}