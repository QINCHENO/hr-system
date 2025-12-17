package com.hrm.service;

import com.hrm.entity.SalaryPayOrder;
import com.hrm.entity.SalaryPayDetail;

import java.util.List;
import java.util.Map;

public interface PayService {
    
    /**
     * 创建薪酬发放单
     */
    boolean createPayOrder(SalaryPayOrder payOrder);
    
    /**
     * 更新薪酬发放单
     */
    boolean updatePayOrder(SalaryPayOrder payOrder);
    
    /**
     * 获取待复核的薪酬发放单
     */
    List<SalaryPayOrder> getPendingPayOrders();
    
    /**
     * 复核薪酬发放单
     */
    boolean reviewPayOrder(String orderId, boolean approved, String remark);
    
    /**
     * 根据ID获取薪酬发放单
     */
    SalaryPayOrder getPayOrderById(String orderId);
    
    /**
     * 查询薪酬发放单列表
     */
    List<SalaryPayOrder> listPayOrders(String orgId, String startDate, String endDate, Integer status);
    
    /**
     * 生成机构月度薪酬单
     */
    SalaryPayOrder generateMonthlyPayOrder(String orgId, String month);
    
    /**
     * 获取薪酬发放明细
     */
    List<SalaryPayDetail> getPayDetailsByOrderId(String orderId);
    
    /**
     * 更新薪酬发放明细
     */
    boolean updatePayDetail(SalaryPayDetail detail);
    
    /**
     * 获取员工薪酬历史
     */
    List<SalaryPayDetail> getEmployeeSalaryHistory(String archiveId, String startMonth, String endMonth);
    
    /**
     * 计算薪酬发放总额
     */
    Map<String, Object> calculatePayOrderTotal(String orderId);
    
    /**
     * 导出薪酬单
     */
    byte[] exportPayOrder(String orderId);
    
    /**
     * 获取薪酬发放统计
     */
    Map<String, Object> getPayStatistics();
}