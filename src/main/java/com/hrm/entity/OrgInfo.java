package com.hrm.entity;

import lombok.Data;
import java.util.Date;

@Data
public class OrgInfo {
    private String orgId;
    private String orgName;
    private Integer orgLevel;  // 1-一级，2-二级，3-三级
    private String parentOrgId;
    private Date createTime;
    private Date updateTime;
    
    // 关联字段
    private String parentOrgName;
}