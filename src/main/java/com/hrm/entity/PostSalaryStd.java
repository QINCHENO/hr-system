package com.hrm.entity;

import lombok.Data;
import java.util.Date;

@Data
public class PostSalaryStd {
    private String postStdId;      // 关联记录ID
    private String postId;         // 职位ID
    private Integer title;         // 职称（1-初级，2-中级，3-高级）
    private String salaryStdId;    // 薪酬标准ID
    private Date effectiveTime;    // 生效时间
    private Date invalidTime;      // 失效时间
    private Date createTime;       // 创建时间
    
    // 关联字段
    private PostInfo postInfo;
    private SalaryStandard salaryStandard;
    private String titleName;      // 职称名称
    
    public String getTitleName() {
        if (title == null) return "";
        switch (title) {
            case 1: return "初级";
            case 2: return "中级";
            case 3: return "高级";
            default: return "未知";
        }
    }
}