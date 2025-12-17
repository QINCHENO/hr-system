package com.hrm.controller;

import com.hrm.entity.OrgInfo;
import com.hrm.service.OrgService;
import com.hrm.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;


@RestController
@RequestMapping("/api/org")
public class OrgController {
    
    @Autowired
    private OrgService orgService;
    
    /**
     * 添加机构
     */
    @PostMapping("/add")
    public Result addOrg(@RequestBody OrgInfo orgInfo) {
        try {
            boolean success = orgService.addOrg(orgInfo);
            return success ? Result.success("机构添加成功") : Result.error("添加失败");
        } catch (Exception e) {
            return Result.error("系统错误: " + e.getMessage());
        }
    }
    
    /**
     * 更新机构
     */
    @PutMapping("/update")
    public Result updateOrg(@RequestBody OrgInfo orgInfo) {
        try {
            boolean success = orgService.updateOrg(orgInfo);
            return success ? Result.success("机构更新成功") : Result.error("更新失败");
        } catch (Exception e) {
            return Result.error("系统错误: " + e.getMessage());
        }
    }
    
    /**
     * 删除机构
     */
    @DeleteMapping("/delete/{orgId}")
    public Result deleteOrg(@PathVariable String orgId) {
        try {
            boolean success = orgService.deleteOrg(orgId);
            return success ? Result.success("机构删除成功") : Result.error("删除失败");
        } catch (Exception e) {
            return Result.error("系统错误: " + e.getMessage());
        }
    }
    
    /**
     * 获取机构详情
     */
    @GetMapping("/detail/{orgId}")
    public Result getOrgDetail(@PathVariable String orgId) {
        try {
            OrgInfo orgInfo = orgService.getOrgById(orgId);
            if (orgInfo == null) {
                return Result.error("机构不存在");
            }
            return Result.success(orgInfo);
        } catch (Exception e) {
            return Result.error("获取机构详情失败: " + e.getMessage());
        }
    }
    
    /**
     * 获取所有一级机构
     */
    @GetMapping("/level1")
    public Result getLevel1Orgs() {
        try {
            List<OrgInfo> list = orgService.getOrgsByLevel(1);
            return Result.success(list);
        } catch (Exception e) {
            return Result.error("查询失败: " + e.getMessage());
        }
    }
    
    /**
     * 根据父机构获取子机构
     */
    @GetMapping("/children/{parentOrgId}")
    public Result getChildrenOrgs(@PathVariable String parentOrgId) {
        try {
            List<OrgInfo> list = orgService.getChildrenOrgs(parentOrgId);
            return Result.success(list);
        } catch (Exception e) {
            return Result.error("查询失败: " + e.getMessage());
        }
    }
    
    /**
     * 获取机构树
     */
    @GetMapping("/tree")
    public Result getOrgTree() {
        try {
            List<OrgInfo> tree = orgService.getOrgTree();
            return Result.success(tree);
        } catch (Exception e) {
            return Result.error("获取机构树失败: " + e.getMessage());
        }
    }
    
    /**
     * 搜索机构
     */
    @GetMapping("/search")
    public Result searchOrgs(@RequestParam String keyword) {
        try {
            List<OrgInfo> list = orgService.searchOrgs(keyword);
            return Result.success(list);
        } catch (Exception e) {
            return Result.error("搜索失败: " + e.getMessage());
        }
    }
    
    /**
     * 获取机构统计
     */
    @GetMapping("/statistics")
    public Result getOrgStatistics() {
        try {
            Map<String, Object> stats = orgService.getOrgStatistics();
            return Result.success(stats);
        } catch (Exception e) {
            return Result.error("获取统计信息失败: " + e.getMessage());
        }
    }
}