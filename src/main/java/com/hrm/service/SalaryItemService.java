package com.hrm.service;

import com.hrm.entity.SalaryItem;

import java.util.List;

public interface SalaryItemService {
    
    /**
     * 添加薪酬项目
     */
    boolean addSalaryItem(SalaryItem salaryItem);
    
    /**
     * 更新薪酬项目
     */
    boolean updateSalaryItem(SalaryItem salaryItem);
    
    /**
     * 删除薪酬项目
     */
    boolean deleteSalaryItem(String itemId);
    
    /**
     * 根据ID获取薪酬项目
     */
    SalaryItem getSalaryItemById(String itemId);
    
    /**
     * 获取所有薪酬项目
     */
    List<SalaryItem> getAllSalaryItems();
    
    /**
     * 根据类型获取薪酬项目
     */
    List<SalaryItem> getSalaryItemsByType(Integer itemType);
    
    /**
     * 搜索薪酬项目
     */
    List<SalaryItem> searchSalaryItems(String keyword);
    
    /**
     * 获取默认薪酬项目（用于初始化）
     */
    List<SalaryItem> getDefaultSalaryItems();
}