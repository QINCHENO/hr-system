package com.hrm.entity;

import lombok.Data;
import java.util.Date;

@Data
public class ArchiveChange {
    private String changeId;        // 变更记录ID
    private String archiveId;       // 关联档案ID
    private String changeContent;   // 变更内容（字段 + 新旧值）
    private Integer salaryImpact;   // 薪资影响标记：0-无影响，1-有影响
    private String changer;         // 变更人
    private Date changeTime;        // 变更时间
    private Integer reviewStatus;   // 复核状态：1-待复核，2-已通过，3-已驳回
    private String reviewer;        // 复核人
    private Date reviewTime;        // 复核时间
    private String reviewRemark;    // 复核意见
    
    // 关联字段
    private EmployeeArchive employee;
    private String empName;
    private String statusName;
    
    public String getStatusName() {
        if (reviewStatus == null) return "";
        switch (reviewStatus) {
            case 1: return "待复核";
            case 2: return "已通过";
            case 3: return "已驳回";
            default: return "未知";
        }
    }
}