package com.hrm.entity;

import lombok.Data;
import java.util.Date;

@Data
public class SalaryPayOrder {
    private String payOrderId;         // 薪酬单号
    private String orgId;              // 机构ID
    private Integer totalPerson;       // 总人数
    private Double totalBaseSalary;    // 基本薪酬总额
    private String registrant;         // 登记人
    private Date registTime;           // 登记时间
    private Integer payStatus;         // 发放状态：1-待复核，2-执行中，3-已完成
    private String reviewer;           // 复核人
    private Date reviewTime;           // 复核时间
    private Date payDate;              // 发放日期
    private Date updateTime;           // 更新时间
    
    // 关联字段
    private OrgInfo orgInfo;
    private String orgName;
    private String statusName;
    
    public String getStatusName() {
        if (payStatus == null) return "";
        switch (payStatus) {
            case 1: return "待复核";
            case 2: return "执行中";
            case 3: return "已完成";
            default: return "未知";
        }
    }
}