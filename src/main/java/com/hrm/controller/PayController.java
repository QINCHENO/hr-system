package com.hrm.controller;

import com.hrm.entity.SalaryPayOrder;
import com.hrm.entity.SalaryPayDetail;
import com.hrm.service.PayService;
import com.hrm.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/pay")
public class PayController {
    
    @Autowired
    private PayService payService;
    
    /**
     * 创建薪酬发放单
     */
    @PostMapping("/order/create")
    public Result createPayOrder(@RequestBody SalaryPayOrder payOrder) {
        try {
            boolean success = payService.createPayOrder(payOrder);
            return success ? Result.success("薪酬发放单创建成功") : Result.error("创建失败");
        } catch (Exception e) {
            return Result.error("系统错误: " + e.getMessage());
        }
    }
    
    /**
     * 更新薪酬发放单
     */
    @PutMapping("/order/update")
    public Result updatePayOrder(@RequestBody SalaryPayOrder payOrder) {
        try {
            boolean success = payService.updatePayOrder(payOrder);
            return success ? Result.success("薪酬发放单更新成功") : Result.error("更新失败");
        } catch (Exception e) {
            return Result.error("系统错误: " + e.getMessage());
        }
    }
    
    /**
     * 获取待复核的薪酬发放单
     */
    @GetMapping("/order/pending")
    public Result getPendingPayOrders() {
        try {
            List<SalaryPayOrder> list = payService.getPendingPayOrders();
            return Result.success(list);
        } catch (Exception e) {
            return Result.error("查询失败: " + e.getMessage());
        }
    }
    
    /**
     * 复核薪酬发放单
     */
    @PostMapping("/order/review/{orderId}")
    public Result reviewPayOrder(@PathVariable String orderId,
                                @RequestParam boolean approved,
                                @RequestParam(required = false) String remark) {
        try {
            boolean success = payService.reviewPayOrder(orderId, approved, remark);
            String message = approved ? "薪酬发放单复核通过" : "薪酬发放单复核驳回";
            return success ? Result.success(message) : Result.error("复核失败");
        } catch (Exception e) {
            return Result.error("系统错误: " + e.getMessage());
        }
    }
    
    /**
     * 获取薪酬发放单详情
     */
    @GetMapping("/order/detail/{orderId}")
    public Result getPayOrderDetail(@PathVariable String orderId) {
        try {
            SalaryPayOrder order = payService.getPayOrderById(orderId);
            if (order == null) {
                return Result.error("薪酬发放单不存在");
            }
            return Result.success(order);
        } catch (Exception e) {
            return Result.error("获取详情失败: " + e.getMessage());
        }
    }
    
    /**
     * 查询薪酬发放单
     */
    @GetMapping("/order/list")
    public Result listPayOrders(@RequestParam(required = false) String orgId,
                               @RequestParam(required = false) String startDate,
                               @RequestParam(required = false) String endDate,
                               @RequestParam(required = false) Integer status) {
        try {
            List<SalaryPayOrder> list = payService.listPayOrders(orgId, startDate, endDate, status);
            return Result.success(list);
        } catch (Exception e) {
            return Result.error("查询失败: " + e.getMessage());
        }
    }
    
    /**
     * 生成机构月度薪酬单
     */
    @PostMapping("/order/generate")
    public Result generateMonthlyPayOrder(@RequestBody Map<String, Object> data) {
        try {
            String orgId = (String) data.get("orgId");
            String month = (String) data.get("month"); // 格式：2025-01
            
            SalaryPayOrder order = payService.generateMonthlyPayOrder(orgId, month);
            Result result = Result.success("薪酬单生成成功");
            result.setData(order);
            return result;
        } catch (Exception e) {
            return Result.error("生成失败: " + e.getMessage());
        }
    }
    
    /**
     * 获取薪酬发放明细
     */
    @GetMapping("/detail/list/{orderId}")
    public Result getPayDetails(@PathVariable String orderId) {
        try {
            List<SalaryPayDetail> details = payService.getPayDetailsByOrderId(orderId);
            return Result.success(details);
        } catch (Exception e) {
            return Result.error("获取明细失败: " + e.getMessage());
        }
    }
    
    /**
     * 更新薪酬发放明细
     */
    @PutMapping("/detail/update")
    public Result updatePayDetail(@RequestBody SalaryPayDetail detail) {
        try {
            boolean success = payService.updatePayDetail(detail);
            return success ? Result.success("明细更新成功") : Result.error("更新失败");
        } catch (Exception e) {
            return Result.error("系统错误: " + e.getMessage());
        }
    }
    
    /**
     * 获取员工薪酬历史
     */
    @GetMapping("/history/{archiveId}")
    public Result getSalaryHistory(@PathVariable String archiveId,
                                  @RequestParam(required = false) String startMonth,
                                  @RequestParam(required = false) String endMonth) {
        try {
            List<SalaryPayDetail> history = payService.getEmployeeSalaryHistory(archiveId, startMonth, endMonth);
            return Result.success(history);
        } catch (Exception e) {
            return Result.error("获取历史失败: " + e.getMessage());
        }
    }
    
    /**
     * 导出薪酬单
     */
    @GetMapping("/order/export/{orderId}")
    public Result exportPayOrder(@PathVariable String orderId) {
        try {
            List<SalaryPayDetail> details = payService.getPayDetailsByOrderId(orderId);
            // TODO: 实现Excel导出逻辑
            Result result = Result.success("导出功能开发中");
            result.setData(details);
            return result;
        } catch (Exception e) {
            return Result.error("导出失败: " + e.getMessage());
        }
    }
}