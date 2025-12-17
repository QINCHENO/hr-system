package com.hrm.entity;

import lombok.Data;
import java.util.Date;

@Data
public class RewardPunish {
    private String rpId;          // 奖惩记录ID
    private String archiveId;     // 员工档案ID
    private Integer rpType;       // 奖惩类型：1-奖励，2-惩罚
    private String rpReason;      // 奖惩原因
    private Double rpAmount;      // 奖惩金额（奖励为正，惩罚为负）
    private Date rpDate;          // 奖惩生效日期
    private Integer rpStatus;     // 生效状态：1-待审批，2-已生效，3-已作废
    private String creator;       // 记录创建人
    private Date createTime;      // 创建时间
    private Date updateTime;      // 更新时间
    
    // 关联字段
    private EmployeeArchive employee;
    private String empName;
    private String typeName;
    private String statusName;
    
    public String getTypeName() {
        if (rpType == null) return "";
        return rpType == 1 ? "奖励" : "惩罚";
    }
    
    public String getStatusName() {
        if (rpStatus == null) return "";
        switch (rpStatus) {
            case 1: return "待审批";
            case 2: return "已生效";
            case 3: return "已作废";
            default: return "未知";
        }
    }
}