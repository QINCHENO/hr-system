package com.hrm.entity;

import lombok.Data;
import java.util.Date;

@Data
public class SalaryPayDetail {
    private String payDetailId;            // 发放明细ID
    private String payOrderId;             // 薪酬单号
    private String archiveId;              // 员工档案ID
    private Double baseSalary;             // 基本工资
    private Double performanceBonus;       // 绩效奖金
    private Double trafficSubsidy;         // 交通补贴
    private Double mealSubsidy;            // 餐费补贴
    private Double pensionInsurance;       // 养老保险
    private Double medicalInsurance;       // 医疗保险
    private Double unemploymentInsurance;  // 失业保险
    private Double housingFund;            // 住房公积金
    private Double rewardAmount;           // 奖励金额
    private Double deductAmount;           // 应扣金额
    private Double attendanceDeduct;       // 考勤扣款
    private Double rpAmount;               // 奖惩金额
    private Double actualPay;              // 实发金额
    private Date updateTime;               // 更新时间
    
    // 关联字段
    private EmployeeArchive employee;
    private SalaryPayOrder payOrder;
    private String empName;
    private String orgName;
    
    // 计算实发金额
    public Double calculateActualPay() {
        double totalIncome = baseSalary + performanceBonus + trafficSubsidy + 
                           mealSubsidy + rewardAmount + (rpAmount != null ? rpAmount : 0);
        double totalDeduct = pensionInsurance + medicalInsurance + unemploymentInsurance + 
                           housingFund + deductAmount + attendanceDeduct;
        return totalIncome - totalDeduct;
    }
}