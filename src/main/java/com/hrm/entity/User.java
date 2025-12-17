package com.hrm.entity;

import lombok.Data;
import java.util.Date;

@Data
public class User {
    private String userId;
    private String username;
    private String password;
    private String realName;
    private String roleId;
    private String orgId;
    private Integer status;  // 1-正常，0-禁用
    private Date createTime;
    
    // 关联字段
    private String roleName;
    private String orgName;

    public String getRole() {
    }
}