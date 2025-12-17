package com.hrm.controller;

import com.hrm.entity.AttendanceInfo;
import com.hrm.service.AttendanceService;
import com.hrm.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/attendance")
public class AttendanceController {
    
    @Autowired
    private AttendanceService attendanceService;
    
    /**
     * 记录考勤
     */
    @PostMapping("/record")
    public Result recordAttendance(@RequestBody AttendanceInfo attendanceInfo) {
        try {
            boolean success = attendanceService.recordAttendance(attendanceInfo);
            return success ? Result.success("考勤记录成功") : Result.error("记录失败");
        } catch (Exception e) {
            return Result.error("系统错误: " + e.getMessage());
        }
    }
    
    /**
     * 批量记录考勤
     */
    @PostMapping("/record/batch")
    public Result batchRecordAttendance(@RequestBody List<AttendanceInfo> attendanceList) {
        try {
            boolean success = attendanceService.batchRecordAttendance(attendanceList);
            return success ? Result.success("批量考勤记录成功") : Result.error("记录失败");
        } catch (Exception e) {
            return Result.error("系统错误: " + e.getMessage());
        }
    }
    
    /**
     * 更新考勤记录
     */
    @PutMapping("/update")
    public Result updateAttendance(@RequestBody AttendanceInfo attendanceInfo) {
        try {
            boolean success = attendanceService.updateAttendance(attendanceInfo);
            return success ? Result.success("考勤更新成功") : Result.error("更新失败");
        } catch (Exception e) {
            return Result.error("系统错误: " + e.getMessage());
        }
    }
    
    /**
     * 删除考勤记录
     */
    @DeleteMapping("/delete/{attendanceId}")
    public Result deleteAttendance(@PathVariable String attendanceId) {
        try {
            boolean success = attendanceService.deleteAttendance(attendanceId);
            return success ? Result.success("考勤删除成功") : Result.error("删除失败");
        } catch (Exception e) {
            return Result.error("系统错误: " + e.getMessage());
        }
    }
    
    /**
     * 查询员工考勤记录
     */
    @GetMapping("/employee/{archiveId}")
    public Result getEmployeeAttendance(@PathVariable String archiveId,
                                       @RequestParam(required = false) String startDate,
                                       @RequestParam(required = false) String endDate) {
        try {
            List<AttendanceInfo> list = attendanceService.getEmployeeAttendance(archiveId, startDate, endDate);
            return Result.success(list);
        } catch (Exception e) {
            return Result.error("查询失败: " + e.getMessage());
        }
    }
    
    /**
     * 查询部门考勤记录
     */
    @GetMapping("/department/{orgId}")
    public Result getDepartmentAttendance(@PathVariable String orgId,
                                         @RequestParam String date) {
        try {
            List<AttendanceInfo> list = attendanceService.getDepartmentAttendance(orgId, date);
            return Result.success(list);
        } catch (Exception e) {
            return Result.error("查询失败: " + e.getMessage());
        }
    }
    
    /**
     * 统计月度考勤
     */
    @GetMapping("/statistics/monthly")
    public Result getMonthlyStatistics(@RequestParam String month) {
        try {
            Map<String, Object> stats = attendanceService.getMonthlyStatistics(month);
            return Result.success(stats);
        } catch (Exception e) {
            return Result.error("统计失败: " + e.getMessage());
        }
    }
    
    /**
     * 获取考勤异常记录
     */
    @GetMapping("/abnormal")
    public Result getAbnormalAttendance(@RequestParam(required = false) String startDate,
                                       @RequestParam(required = false) String endDate) {
        try {
            List<AttendanceInfo> list = attendanceService.getAbnormalAttendance(startDate, endDate);
            return Result.success(list);
        } catch (Exception e) {
            return Result.error("查询失败: " + e.getMessage());
        }
    }
    
    /**
     * 导入考勤数据
     */
    @PostMapping("/import")
    public Result importAttendance(@RequestBody List<Map<String, Object>> data) {
        try {
            boolean success = attendanceService.importAttendanceData(data);
            return success ? Result.success("考勤数据导入成功") : Result.error("导入失败");
        } catch (Exception e) {
            return Result.error("导入失败: " + e.getMessage());
        }
    }
}