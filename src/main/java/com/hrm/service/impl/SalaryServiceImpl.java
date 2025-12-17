package com.hrm.service.impl;

import com.hrm.entity.SalaryStandard;
import com.hrm.entity.SalaryStdItem;
import com.hrm.mapper.*;
import com.hrm.service.SalaryService;
import com.hrm.util.IdGenerator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class SalaryServiceImpl implements SalaryService {
    
    @Autowired
    private SalaryStandardMapper salaryStandardMapper;
    
    @Autowired
    private SalaryStdItemMapper salaryStdItemMapper;
    
    @Autowired
    private PostSalaryStdMapper postSalaryStdMapper;
    
    @Autowired
    private ArchiveMapper archiveMapper;
    
    @Autowired
    private AttendanceMapper attendanceMapper;
    
    @Autowired
    private RewardPunishMapper rewardPunishMapper;
    
    @Override
    @Transactional
    public boolean createSalaryStandard(SalaryStandard salaryStandard) {
        try {
            // 生成薪酬标准ID
            String stdId = IdGenerator.generateSalaryStdId();
            salaryStandard.setSalaryStdId(stdId);
            salaryStandard.setStdStatus(1); // 待复核
            salaryStandard.setRegistTime(new Date());
            
            int result = salaryStandardMapper.insert(salaryStandard);
            return result > 0;
        } catch (Exception e) {
            throw new RuntimeException("创建薪酬标准失败: " + e.getMessage());
        }
    }
    
    @Override
    @Transactional
    public boolean updateSalaryStandard(SalaryStandard salaryStandard) {
        try {
            salaryStandard.setUpdateTime(new Date());
            int result = salaryStandardMapper.update(salaryStandard);
            return result > 0;
        } catch (Exception e) {
            throw new RuntimeException("更新薪酬标准失败: " + e.getMessage());
        }
    }
    
    @Override
    @Transactional
    public boolean deleteSalaryStandard(String stdId) {
        try {
            // 检查是否有关联的岗位
            int linkedCount = salaryStandardMapper.hasLinkedPosts(stdId);
            if (linkedCount > 0) {
                throw new RuntimeException("该薪酬标准已被岗位关联，不能删除");
            }
            
            int result = salaryStandardMapper.delete(stdId);
            return result > 0;
        } catch (Exception e) {
            throw new RuntimeException("删除薪酬标准失败: " + e.getMessage());
        }
    }
    
    @Override
    public SalaryStandard getSalaryStandardById(String stdId) {
        return salaryStandardMapper.selectById(stdId);
    }
    
    @Override
    public List<SalaryStandard> getPendingSalaryStandards() {
        return salaryStandardMapper.selectByStatus(1);
    }
    
    @Override
    @Transactional
    public boolean reviewSalaryStandard(String stdId, boolean approved, String remark) {
        try {
            SalaryStandard standard = new SalaryStandard();
            standard.setSalaryStdId(stdId);
            standard.setStdStatus(approved ? 2 : 3); // 2-已通过，3-已驳回
            standard.setReviewTime(new Date());
            standard.setReviewer("system"); // TODO: 从session获取
            standard.setReviewRemark(remark);
            standard.setUpdateTime(new Date());
            
            int result = salaryStandardMapper.update(standard);
            return result > 0;
        } catch (Exception e) {
            throw new RuntimeException("复核薪酬标准失败: " + e.getMessage());
        }
    }
    
    @Override
    public List<SalaryStandard> listSalaryStandards(String keyword, String postId, Integer status) {
        Map<String, Object> params = new HashMap<>();
        params.put("keyword", keyword);
        params.put("postId", postId);
        params.put("status", status);
        return salaryStandardMapper.selectByCondition(params);
    }
    
    @Override
    @Transactional
    public boolean setSalaryStandardItems(String stdId, List<SalaryStdItem> items) {
        try {
            // 先删除原有的明细项
            salaryStdItemMapper.deleteByStdId(stdId);
            
            // 批量插入新的明细项
            if (items != null && !items.isEmpty()) {
                for (SalaryStdItem item : items) {
                    item.setStdItemId(IdGenerator.generateId("ITEM"));
                    item.setSalaryStdId(stdId);
                }
                salaryStdItemMapper.batchInsert(items);
            }
            
            return true;
        } catch (Exception e) {
            throw new RuntimeException("设置薪酬标准明细项失败: " + e.getMessage());
        }
    }
    
    @Override
    public List<SalaryStdItem> getSalaryStandardItems(String stdId) {
        return salaryStdItemMapper.selectByStdId(stdId);
    }
    
    @Override
    @Transactional
    public boolean linkPostToSalaryStandard(String postId, Integer title, String stdId) {
        try {
            // 失效旧的关联
            postSalaryStdMapper.invalidateOld(postId, title);
            
            // 创建新的关联
            com.hrm.entity.PostSalaryStd postSalaryStd = new com.hrm.entity.PostSalaryStd();
            postSalaryStd.setPostStdId(IdGenerator.generateId("PSTD"));
            postSalaryStd.setPostId(postId);
            postSalaryStd.setTitle(title);
            postSalaryStd.setSalaryStdId(stdId);
            postSalaryStd.setEffectiveTime(new Date());
            postSalaryStd.setCreateTime(new Date());
            
            int result = postSalaryStdMapper.insert(postSalaryStd);
            return result > 0;
        } catch (Exception e) {
            throw new RuntimeException("关联岗位和薪酬标准失败: " + e.getMessage());
        }
    }
    
    @Override
    public List<SalaryStandard> getSalaryStandardByPost(String postId, Integer title) {
        return salaryStandardMapper.selectByPostId(postId);
    }
    
    @Override
    public Map<String, Object> calculateEmployeeSalary(String archiveId, String month) {
        Map<String, Object> result = new HashMap<>();
        
        try {
            // 1. 获取员工信息
            com.hrm.entity.EmployeeArchive employee = archiveMapper.selectById(archiveId);
            if (employee == null) {
                throw new RuntimeException("员工不存在");
            }
            
            // 2. 获取当前有效的薪酬标准
            com.hrm.entity.PostSalaryStd postSalaryStd = postSalaryStdMapper
                .selectCurrentByPostAndTitle(employee.getPostId(), employee.getTitle());
            
            if (postSalaryStd == null) {
                throw new RuntimeException("该员工没有配置薪酬标准");
            }
            
            // 3. 获取薪酬标准明细
            List<SalaryStdItem> items = salaryStdItemMapper.selectByStdId(postSalaryStd.getSalaryStdId());
            
            // 4. 计算考勤扣款
            Map<String, Object> attendanceStats = attendanceMapper
                .selectEmployeeMonthlyStats(archiveId, month);
            
            // 5. 计算奖惩金额
            List<com.hrm.entity.RewardPunish> rewards = rewardPunishMapper
                .selectEffectiveByMonth(archiveId, month);
            
            // 6. 计算结果
            result.put("employee", employee);
            result.put("salaryStandard", getSalaryStandardById(postSalaryStd.getSalaryStdId()));
            result.put("items", items);
            result.put("attendanceStats", attendanceStats);
            result.put("rewards", rewards);
            
            // 计算总额
            double totalIncome = items.stream()
                .filter(item -> item.getItemType() == 1)
                .mapToDouble(SalaryStdItem::getAmount)
                .sum();
            
            double totalDeduct = items.stream()
                .filter(item -> item.getItemType() == 2)
                .mapToDouble(SalaryStdItem::getAmount)
                .sum();
            
            double rewardTotal = rewards.stream()
                .mapToDouble(com.hrm.entity.RewardPunish::getRpAmount)
                .sum();
            
            double attendanceDeduct = attendanceStats != null ? 
                (Double) attendanceStats.getOrDefault("attendance_deduct", 0.0) : 0.0;
            
            double actualPay = totalIncome + rewardTotal - totalDeduct - attendanceDeduct;
            
            result.put("totalIncome", totalIncome);
            result.put("totalDeduct", totalDeduct);
            result.put("rewardTotal", rewardTotal);
            result.put("attendanceDeduct", attendanceDeduct);
            result.put("actualPay", actualPay);
            
        } catch (Exception e) {
            throw new RuntimeException("计算员工薪资失败: " + e.getMessage());
        }
        
        return result;
    }
    
    @Override
    public SalaryStandard getCurrentSalaryStandard(String postId, Integer title) {
        com.hrm.entity.PostSalaryStd postSalaryStd = postSalaryStdMapper
            .selectCurrentByPostAndTitle(postId, title);
        if (postSalaryStd == null) {
            return null;
        }
        return getSalaryStandardById(postSalaryStd.getSalaryStdId());
    }
    
    @Override
    public Map<String, Object> getSalaryStatistics() {
        return salaryStandardMapper.selectStatistics();
    }
}