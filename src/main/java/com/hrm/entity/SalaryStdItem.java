package com.hrm.entity;

import lombok.Data;
import java.util.Date;

@Data
public class SalaryStdItem {
    private String stdItemId;      // 明细项ID
    private String salaryStdId;    // 薪酬标准ID
    private String itemId;         // 项目ID（如：基本工资）
    private String itemName;       // 项目名称
    private Double amount;         // 项目金额
    private Integer itemType;      // 项目类型：1-收入项，2-扣除项
    private String calculateRule;  // 计算规则
    private Date createTime;       // 创建时间
    
    // 关联字段
    private SalaryStandard salaryStandard;
}