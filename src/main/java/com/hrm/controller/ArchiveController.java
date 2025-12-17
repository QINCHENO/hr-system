package com.hrm.controller;

import com.hrm.entity.EmployeeArchive;
import com.hrm.service.ArchiveService;
import com.hrm.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Map;
import java.util.Map;

@RestController
@RequestMapping("/api/archive")
public class ArchiveController {
    
    @Autowired
    private ArchiveService archiveService;
    
    /**
     * 档案登记
     */
    @PostMapping("/register")
    public Result registerArchive(@RequestBody EmployeeArchive archive) {
        try {
            boolean success = archiveService.registerArchive(archive);
            return success ? Result.success("档案登记成功") : Result.error("登记失败");
        } catch (Exception e) {
            return Result.error("系统错误: " + e.getMessage());
        }
    }
    
    /**
     * 上传员工照片
     */
    @PostMapping("/upload-photo")
    public Result uploadPhoto(@RequestParam("file") MultipartFile file,
                             @RequestParam("archiveId") String archiveId) {
        try {
            if (file.isEmpty()) {
                return Result.error("请选择文件");
            }
            
            // 检查文件类型
            String contentType = file.getContentType();
            if (!contentType.startsWith("image/")) {
                return Result.error("只能上传图片文件");
            }
            
            // 保存文件并更新档案
            String photoUrl = archiveService.saveEmployeePhoto(archiveId, file);
            Result result = Result.success("照片上传成功");
            result.setData(photoUrl);
            return result;
            
        } catch (Exception e) {
            return Result.error("照片上传失败: " + e.getMessage());
        }
    }
    
    /**
     * 获取待复核档案列表
     */
    @GetMapping("/pending")
    public Result getPendingArchives() {
        try {
            List<EmployeeArchive> list = archiveService.getPendingArchives();
            return Result.success(list);
        } catch (Exception e) {
            return Result.error("查询失败: " + e.getMessage());
        }
    }
    
    /**
     * 档案复核
     */
    @PostMapping("/review/{archiveId}")
    public Result reviewArchive(@PathVariable String archiveId,
                               @RequestParam boolean approved,
                               @RequestParam(required = false) String remark) {
        try {
            boolean success = archiveService.reviewArchive(archiveId, approved, remark);
            String message = approved ? "档案复核通过" : "档案复核驳回";
            return success ? Result.success(message) : Result.error("复核失败");
        } catch (Exception e) {
            return Result.error("系统错误: " + e.getMessage());
        }
    }
    
    /**
     * 档案查询
     */
    @GetMapping("/list")
    public Result listArchives(@RequestParam(required = false) String orgId,
                              @RequestParam(required = false) String postId,
                              @RequestParam(required = false) String startDate,
                              @RequestParam(required = false) String endDate) {
        try {
            List<EmployeeArchive> list = archiveService.listArchives(orgId, postId, startDate, endDate);
            return Result.success(list);
        } catch (Exception e) {
            return Result.error("查询失败: " + e.getMessage());
        }
    }
    
    /**
     * 获取档案详情
     */
    @GetMapping("/detail/{archiveId}")
    public Result getArchiveDetail(@PathVariable String archiveId) {
        try {
            EmployeeArchive archive = archiveService.getArchiveById(archiveId);
            if (archive == null) {
                return Result.error("档案不存在");
            }
            return Result.success(archive);
        } catch (Exception e) {
            return Result.error("获取详情失败: " + e.getMessage());
        }
    }
    
    /**
     * 档案更新
     */
    @PutMapping("/update")
    public Result updateArchive(@RequestBody EmployeeArchive archive) {
        try {
            boolean success = archiveService.updateArchive(archive);
            return success ? Result.success("档案更新成功，等待复核") : Result.error("更新失败");
        } catch (Exception e) {
            return Result.error("系统错误: " + e.getMessage());
        }
    }
    
    /**
     * 档案删除（逻辑删除）
     */
    @DeleteMapping("/delete/{archiveId}")
    public Result deleteArchive(@PathVariable String archiveId) {
        try {
            boolean success = archiveService.deleteArchive(archiveId);
            return success ? Result.success("档案删除成功") : Result.error("删除失败");
        } catch (Exception e) {
            return Result.error("系统错误: " + e.getMessage());
        }
    }
    
    /**
     * 恢复已删除的档案
     */
    @PostMapping("/restore/{archiveId}")
    public Result restoreArchive(@PathVariable String archiveId) {
        try {
            boolean success = archiveService.restoreArchive(archiveId);
            return success ? Result.success("档案恢复成功") : Result.error("恢复失败");
        } catch (Exception e) {
            return Result.error("系统错误: " + e.getMessage());
        }
    }
    
    /**
     * 批量导出档案
     */
    @GetMapping("/export")
    public Result exportArchives(@RequestParam(required = false) String orgId,
                                @RequestParam(required = false) String postId,
                                @RequestParam(required = false) String startDate,
                                @RequestParam(required = false) String endDate) {
        try {
            List<EmployeeArchive> list = archiveService.listArchives(orgId, postId, startDate, endDate);
            // TODO: 实现Excel导出逻辑
            Result result = Result.success("导出功能开发中");
            result.setData(list);
            return result;
        } catch (Exception e) {
            return Result.error("导出失败: " + e.getMessage());
        }
    }
    
    /**
     * 获取统计信息
     */
    @GetMapping("/statistics")
    public Result getStatistics() {
        try {
            Map<String, Object> stats = archiveService.getArchiveStatistics();
            return Result.success(stats);
        } catch (Exception e) {
            return Result.error("获取统计信息失败: " + e.getMessage());
        }
    }
}