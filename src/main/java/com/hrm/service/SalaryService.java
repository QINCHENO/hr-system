package com.hrm.service;

import com.hrm.entity.SalaryStandard;
import com.hrm.entity.SalaryStdItem;

import java.util.List;
import java.util.Map;

public interface SalaryService {
    
    /**
     * 创建薪酬标准
     */
    boolean createSalaryStandard(SalaryStandard salaryStandard);
    
    /**
     * 更新薪酬标准
     */
    boolean updateSalaryStandard(SalaryStandard salaryStandard);
    
    /**
     * 删除薪酬标准
     */
    boolean deleteSalaryStandard(String stdId);
    
    /**
     * 根据ID获取薪酬标准
     */
    SalaryStandard getSalaryStandardById(String stdId);
    
    /**
     * 获取待复核的薪酬标准
     */
    List<SalaryStandard> getPendingSalaryStandards();
    
    /**
     * 复核薪酬标准
     */
    boolean reviewSalaryStandard(String stdId, boolean approved, String remark);
    
    /**
     * 查询薪酬标准列表
     */
    List<SalaryStandard> listSalaryStandards(String keyword, String postId, Integer status);
    
    /**
     * 设置薪酬标准明细项
     */
    boolean setSalaryStandardItems(String stdId, List<SalaryStdItem> items);
    
    /**
     * 获取薪酬标准明细项
     */
    List<SalaryStdItem> getSalaryStandardItems(String stdId);
    
    /**
     * 岗位关联薪酬标准
     */
    boolean linkPostToSalaryStandard(String postId, Integer title, String stdId);
    
    /**
     * 获取岗位的薪酬标准
     */
    List<SalaryStandard> getSalaryStandardByPost(String postId, Integer title);
    
    /**
     * 计算员工薪资
     */
    Map<String, Object> calculateEmployeeSalary(String archiveId, String month);
    
    /**
     * 获取当前有效的薪酬标准
     */
    SalaryStandard getCurrentSalaryStandard(String postId, Integer title);
    
    /**
     * 获取薪酬标准统计
     */
    Map<String, Object> getSalaryStatistics();
}