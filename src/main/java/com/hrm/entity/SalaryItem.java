package com.hrm.entity;

import lombok.Data;
import java.util.Date;

@Data
public class SalaryItem {
    private String itemId;          // 薪酬项目ID
    private String itemName;        // 项目名称（基本工资、交通补助等）
    private Integer itemType;       // 项目类型：1-收入项，2-扣除项
    private String calculateRule;   // 计算规则
    private Date createTime;        // 创建时间
    private Date updateTime;        // 更新时间
    
    // 关联字段
    private String typeName;
    
    public String getTypeName() {
        if (itemType == null) return "";
        return itemType == 1 ? "收入项" : "扣除项";
    }
}