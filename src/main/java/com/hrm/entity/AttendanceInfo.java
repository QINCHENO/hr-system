package com.hrm.entity;

import lombok.Data;
import java.util.Date;

@Data
public class AttendanceInfo {
    private String attendanceId;      // 考勤记录ID
    private String archiveId;         // 员工档案ID
    private Date attendanceDate;      // 考勤日期
    private Integer attendanceStatus; // 考勤状态：1-正常，2-迟到，3-早退，4-旷工，5-请假
    private Integer lateMinutes;      // 迟到分钟数
    private Double leaveDays;         // 请假天数
    private Double absentDays;        // 旷工天数
    private Date createTime;          // 创建时间
    private Date updateTime;          // 更新时间
    
    // 关联字段
    private EmployeeArchive employee;
    private String empName;
    private String statusName;
    
    public String getStatusName() {
        if (attendanceStatus == null) return "";
        switch (attendanceStatus) {
            case 1: return "正常";
            case 2: return "迟到";
            case 3: return "早退";
            case 4: return "旷工";
            case 5: return "请假";
            default: return "未知";
        }
    }
}