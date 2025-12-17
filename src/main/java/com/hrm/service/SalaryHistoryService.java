package com.hrm.service;

import com.hrm.entity.SalaryHistory;

import java.util.List;
import java.util.Map;

public interface SalaryHistoryService {
    
    /**
     * 记录薪资变更历史
     */
    boolean recordSalaryHistory(SalaryHistory salaryHistory);
    
    /**
     * 查询员工薪资历史
     */
    List<SalaryHistory> getEmployeeSalaryHistory(String archiveId, Integer changeType, String startTime, String endTime);
    
    /**
     * 查询所有薪资历史
     */
    List<SalaryHistory> getAllSalaryHistory(Integer changeType, String startTime, String endTime, String keyword);
    
    /**
     * 根据ID获取薪资历史
     */
    SalaryHistory getSalaryHistoryById(String historyId);
    
    /**
     * 删除薪资历史记录
     */
    boolean deleteSalaryHistory(String historyId);
    
    /**
     * 记录薪酬标准变更
     */
    boolean recordSalaryStandardChange(String archiveId, String originalStdId, String newStdId, String reason);
    
    /**
     * 记录薪酬发放变更
     */
    boolean recordSalaryPayChange(String archiveId, Map<String, Object> originalData, 
                                 Map<String, Object> newData, String reason);
}