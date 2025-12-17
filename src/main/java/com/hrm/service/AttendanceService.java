package com.hrm.service;

import com.hrm.entity.AttendanceInfo;

import java.util.List;
import java.util.Map;

public interface AttendanceService {
    
    /**
     * 记录考勤
     */
    boolean recordAttendance(AttendanceInfo attendanceInfo);
    
    /**
     * 批量记录考勤
     */
    boolean batchRecordAttendance(List<AttendanceInfo> attendanceList);
    
    /**
     * 更新考勤记录
     */
    boolean updateAttendance(AttendanceInfo attendanceInfo);
    
    /**
     * 删除考勤记录
     */
    boolean deleteAttendance(String attendanceId);
    
    /**
     * 查询员工考勤记录
     */
    List<AttendanceInfo> getEmployeeAttendance(String archiveId, String startDate, String endDate);
    
    /**
     * 查询部门考勤记录
     */
    List<AttendanceInfo> getDepartmentAttendance(String orgId, String date);
    
    /**
     * 统计月度考勤
     */
    Map<String, Object> getMonthlyStatistics(String month);
    
    /**
     * 获取考勤异常记录
     */
    List<AttendanceInfo> getAbnormalAttendance(String startDate, String endDate);
    
    /**
     * 导入考勤数据
     */
    boolean importAttendanceData(List<Map<String, Object>> data);
    
    /**
     * 计算员工月度考勤统计
     */
    Map<String, Object> calculateEmployeeMonthlyAttendance(String archiveId, String month);
    
    /**
     * 获取考勤统计
     */
    Map<String, Object> getAttendanceStatistics(String startDate, String endDate);
}