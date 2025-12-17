package com.hrm.entity;

import lombok.Data;
import java.util.Date;

@Data
public class PostInfo {
    private String postId;        // 职位编号（机构编号 + 职位序号，如 "010101001"）
    private String postName;      // 职位名称（如 "前端工程师"、"测试工程师"）
    private String orgId;         // 所属三级机构编号
    private Date createTime;      // 创建时间
    private Date updateTime;      // 更新时间
    
    // 关联字段
    private OrgInfo orgInfo;      // 关联的机构信息
    private String orgName;       // 机构名称
    private String orgLevelName;  // 机构层级名称
    
    // 辅助方法：获取完整的职位显示名称
    public String getFullPostName() {
        if (orgName != null && postName != null) {
            return orgName + " - " + postName;
        }
        return postName;
    }
    
    // 从职位ID中解析机构ID（如果遵循设计文档的编码规则）
    public String getOrgIdFromPostId() {
        if (postId != null && postId.length() >= 6) {
            // 假设职位ID前6位是机构编号（如：010101001 -> 机构编号010101）
            return postId.substring(0, 6);
        }
        return null;
    }
    
    // 从职位ID中解析职位序号
    public String getPostSeqFromPostId() {
        if (postId != null && postId.length() > 6) {
            return postId.substring(6);
        }
        return null;
    }
}