package com.hrm.entity;

import lombok.Data;
import java.util.Date;

@Data
public class Role {
    private String roleId;        // 角色ID
    private String roleName;      // 角色名称
    private String roleDesc;      // 角色描述
    private String permissions;   // 权限列表（JSON或逗号分隔）
    private Date createTime;      // 创建时间
    
    // 示例权限常量
    public static class Permission {
        public static final String ARCHIVE_MANAGE = "archive:manage";  // 档案管理
        public static final String ARCHIVE_REVIEW = "archive:review";  // 档案复核
        public static final String SALARY_MANAGE = "salary:manage";    // 薪酬管理
        public static final String SALARY_REVIEW = "salary:review";    // 薪酬复核
        public static final String ORG_MANAGE = "org:manage";          // 机构管理
        public static final String POST_MANAGE = "post:manage";        // 职位管理
        public static final String VIEW_SELF = "view:self";            // 查看自己
        public static final String VIEW_ALL = "view:all";              // 查看所有
    }
}