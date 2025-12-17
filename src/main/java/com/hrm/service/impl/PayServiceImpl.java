package com.hrm.service.impl;

import com.hrm.entity.SalaryPayOrder;
import com.hrm.entity.SalaryPayDetail;
import com.hrm.mapper.*;
import com.hrm.service.PayService;
import com.hrm.service.SalaryService;
import com.hrm.service.SalaryService;
import com.hrm.util.IdGenerator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class PayServiceImpl implements PayService {
    
    @Autowired
    private SalaryPayOrderMapper salaryPayOrderMapper;
    
    @Autowired
    private SalaryPayDetailMapper salaryPayDetailMapper;
    
    @Autowired
    private ArchiveMapper archiveMapper;
    
    @Autowired
    private SalaryService salaryService;
    
    @Autowired
    private OrgMapper orgMapper;
    
    @Override
    @Transactional
    public boolean createPayOrder(SalaryPayOrder payOrder) {
        try {
            // 生成薪酬单号
            String orderId = IdGenerator.generatePayOrderId();
            payOrder.setPayOrderId(orderId);
            payOrder.setRegistTime(new Date());
            payOrder.setPayStatus(1); // 待复核
            
            int result = salaryPayOrderMapper.insert(payOrder);
            return result > 0;
        } catch (Exception e) {
            throw new RuntimeException("创建薪酬发放单失败: " + e.getMessage());
        }
    }
    
    @Override
    @Transactional
    public boolean updatePayOrder(SalaryPayOrder payOrder) {
        try {
            payOrder.setUpdateTime(new Date());
            int result = salaryPayOrderMapper.update(payOrder);
            return result > 0;
        } catch (Exception e) {
            throw new RuntimeException("更新薪酬发放单失败: " + e.getMessage());
        }
    }
    
    @Override
    public List<SalaryPayOrder> getPendingPayOrders() {
        return salaryPayOrderMapper.selectByStatus(1);
    }
    
    @Override
    @Transactional
    public boolean reviewPayOrder(String orderId, boolean approved, String remark) {
        try {
            SalaryPayOrder order = new SalaryPayOrder();
            order.setPayOrderId(orderId);
            order.setPayStatus(approved ? 2 : 3); // 2-执行中，3-已驳回
            order.setReviewTime(new Date());
            order.setReviewer("system"); // TODO: 从session获取
            order.setUpdateTime(new Date());
            
            if (approved) {
                order.setPayDate(new Date());
            }
            
            int result = salaryPayOrderMapper.update(order);
            return result > 0;
        } catch (Exception e) {
            throw new RuntimeException("复核薪酬发放单失败: " + e.getMessage());
        }
    }
    
    @Override
    public SalaryPayOrder getPayOrderById(String orderId) {
        return salaryPayOrderMapper.selectById(orderId);
    }
    
    @Override
    public List<SalaryPayOrder> listPayOrders(String orgId, String startDate, String endDate, Integer status) {
        Map<String, Object> params = new HashMap<>();
        params.put("orgId", orgId);
        params.put("startDate", startDate);
        params.put("endDate", endDate);
        params.put("payStatus", status);
        return salaryPayOrderMapper.selectByCondition(params);
    }
    
    @Override
    @Transactional
    public SalaryPayOrder generateMonthlyPayOrder(String orgId, String month) {
        try {
            // 1. 获取机构下的所有员工
            List<com.hrm.entity.EmployeeArchive> employees = archiveMapper.selectByOrgId(orgId);
            
            // 2. 创建薪酬发放单
            SalaryPayOrder payOrder = new SalaryPayOrder();
            payOrder.setPayOrderId(IdGenerator.generatePayOrderId());
            payOrder.setOrgId(orgId);
            payOrder.setTotalPerson(employees.size());
            payOrder.setRegistrant("system"); // TODO: 从session获取
            payOrder.setRegistTime(new Date());
            payOrder.setPayStatus(1); // 待复核
            
            // 3. 为每个员工计算薪资并生成明细
            List<SalaryPayDetail> details = new ArrayList<>();
            double totalBaseSalary = 0;
            
            for (com.hrm.entity.EmployeeArchive employee : employees) {
                // 计算员工月度薪资
                Map<String, Object> salaryData = salaryService.calculateEmployeeSalary(
                    employee.getArchiveId(), month);
                
                SalaryPayDetail detail = new SalaryPayDetail();
                detail.setPayDetailId(IdGenerator.generateId("PD"));
                detail.setPayOrderId(payOrder.getPayOrderId());
                detail.setArchiveId(employee.getArchiveId());
                detail.setBaseSalary((Double) salaryData.getOrDefault("totalIncome", 0.0));
                detail.setActualPay((Double) salaryData.getOrDefault("actualPay", 0.0));
                detail.setUpdateTime(new Date());
                
                details.add(detail);
                totalBaseSalary += detail.getBaseSalary();
            }
            
            payOrder.setTotalBaseSalary(totalBaseSalary);
            
            // 4. 保存薪酬发放单和明细
            salaryPayOrderMapper.insert(payOrder);
            if (!details.isEmpty()) {
                salaryPayDetailMapper.batchInsert(details);
            }
            
            return payOrder;
        } catch (Exception e) {
            throw new RuntimeException("生成月度薪酬单失败: " + e.getMessage());
        }
    }
    
    @Override
    public List<SalaryPayDetail> getPayDetailsByOrderId(String orderId) {
        return salaryPayDetailMapper.selectByOrderId(orderId);
    }
    
    @Override
    @Transactional
    public boolean updatePayDetail(SalaryPayDetail detail) {
        try {
            detail.setUpdateTime(new Date());
            int result = salaryPayDetailMapper.update(detail);
            return result > 0;
        } catch (Exception e) {
            throw new RuntimeException("更新薪酬发放明细失败: " + e.getMessage());
        }
    }
    
    @Override
    public List<SalaryPayDetail> getEmployeeSalaryHistory(String archiveId, String startMonth, String endMonth) {
        Map<String, Object> params = new HashMap<>();
        params.put("archiveId", archiveId);
        params.put("startMonth", startMonth);
        params.put("endMonth", endMonth);
        return salaryPayDetailMapper.selectByArchiveIdAndMonth(params);
    }
    
    @Override
    public Map<String, Object> calculatePayOrderTotal(String orderId) {
        Map<String, Object> result = new HashMap<>();
        
        List<SalaryPayDetail> details = getPayDetailsByOrderId(orderId);
        
        double totalBaseSalary = details.stream()
            .mapToDouble(SalaryPayDetail::getBaseSalary)
            .sum();
        
        double totalActualPay = details.stream()
            .mapToDouble(SalaryPayDetail::getActualPay)
            .sum();
        
        result.put("totalBaseSalary", totalBaseSalary);
        result.put("totalActualPay", totalActualPay);
        result.put("employeeCount", details.size());
        
        return result;
    }
    
    @Override
    public byte[] exportPayOrder(String orderId) {
        // TODO: 实现Excel导出逻辑
        return new byte[0];
    }
    
    @Override
    public Map<String, Object> getPayStatistics() {
        return salaryPayOrderMapper.selectStatistics();
    }
}