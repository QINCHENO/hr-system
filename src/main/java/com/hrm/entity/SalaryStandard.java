package com.hrm.entity;

import lombok.Data;
import java.util.Date;

@Data
public class SalaryStandard {
    private String salaryStdId;
    private String salaryStdName;
    private String maker;
    private String registrant;
    private Date registTime;
    private String postId;
    private Integer stdStatus;  // 1-待复核，2-已通过，3-已驳回
    private String reviewer;
    private Date reviewTime;
    private String reviewRemark;
    private Date updateTime;
    
    // 关联字段
    private String postName;
}