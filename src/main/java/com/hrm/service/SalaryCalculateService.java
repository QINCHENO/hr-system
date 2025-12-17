package com.hrm.service;

import java.util.Map;

public interface SalaryCalculateService {
    
    /**
     * 计算基本工资
     */
    Double calculateBaseSalary(String archiveId);
    
    /**
     * 计算绩效奖金
     */
    Double calculatePerformanceBonus(String archiveId, String month);
    
    /**
     * 计算社保公积金
     */
    Map<String, Double> calculateSocialInsurance(Double baseSalary);
    
    /**
     * 计算考勤扣款
     */
    Double calculateAttendanceDeduct(String archiveId, String month);
    
    /**
     * 计算奖惩金额
     */
    Double calculateRewardPunishAmount(String archiveId, String month);
    
    /**
     * 计算应发工资
     */
    Map<String, Object> calculateShouldPay(String archiveId, String month);
    
    /**
     * 计算实发工资
     */
    Map<String, Object> calculateActualPay(String archiveId, String month);
    
    /**
     * 批量计算员工薪资
     */
    Map<String, Object> batchCalculateSalary(String orgId, String month);
    
    /**
     * 验证薪资计算规则
     */
    boolean validateSalaryRules(Map<String, Object> salaryData);
}