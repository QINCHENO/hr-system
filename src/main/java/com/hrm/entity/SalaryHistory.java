package com.hrm.entity;

import lombok.Data;
import java.util.Date;

@Data
public class SalaryHistory {
    private String historyId;        // 历史记录ID
    private String archiveId;        // 员工档案ID
    private Integer changeType;      // 变更类型：1-薪酬标准变更，2-薪酬发放金额变更
    private String originalContent;  // 变更前内容
    private String newContent;       // 变更后内容
    private String changeReason;     // 变更原因
    private Date changeTime;         // 变更时间
    private String operator;         // 操作人
    
    // 关联字段
    private EmployeeArchive employee;
    private String empName;
    private String typeName;
    
    public String getTypeName() {
        if (changeType == null) return "";
        switch (changeType) {
            case 1: return "薪酬标准变更";
            case 2: return "薪酬发放变更";
            default: return "未知";
        }
    }
}