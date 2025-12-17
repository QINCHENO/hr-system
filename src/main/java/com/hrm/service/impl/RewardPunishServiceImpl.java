package com.hrm.service.impl;

import com.hrm.entity.RewardPunish;
import com.hrm.mapper.RewardPunishMapper;
import com.hrm.service.RewardPunishService;
import com.hrm.util.IdGenerator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class RewardPunishServiceImpl implements RewardPunishService {
    
    @Autowired
    private RewardPunishMapper rewardPunishMapper;
    
    @Override
    @Transactional
    public boolean createRewardPunish(RewardPunish rewardPunish) {
        try {
            // 生成奖惩记录ID
            String rpId = IdGenerator.generateId("RP");
            rewardPunish.setRpId(rpId);
            rewardPunish.setCreateTime(new Date());
            rewardPunish.setRpStatus(1); // 待审批
            
            int result = rewardPunishMapper.insert(rewardPunish);
            return result > 0;
        } catch (Exception e) {
            throw new RuntimeException("创建奖惩记录失败: " + e.getMessage());
        }
    }
    
    @Override
    @Transactional
    public boolean updateRewardPunish(RewardPunish rewardPunish) {
        try {
            rewardPunish.setUpdateTime(new Date());
            int result = rewardPunishMapper.update(rewardPunish);
            return result > 0;
        } catch (Exception e) {
            throw new RuntimeException("更新奖惩记录失败: " + e.getMessage());
        }
    }
    
    @Override
    @Transactional
    public boolean deleteRewardPunish(String rpId) {
        try {
            int result = rewardPunishMapper.delete(rpId);
            return result > 0;
        } catch (Exception e) {
            throw new RuntimeException("删除奖惩记录失败: " + e.getMessage());
        }
    }
    
    @Override
    public List<RewardPunish> getPendingRewardPunish() {
        return rewardPunishMapper.selectByStatus(1);
    }
    
    @Override
    @Transactional
    public boolean approveRewardPunish(String rpId, boolean approved, String remark) {
        try {
            RewardPunish rewardPunish = new RewardPunish();
            rewardPunish.setRpId(rpId);
            rewardPunish.setRpStatus(approved ? 2 : 3); // 2-已生效，3-已作废
            rewardPunish.setUpdateTime(new Date());
            
            int result = rewardPunishMapper.update(rewardPunish);
            return result > 0;
        } catch (Exception e) {
            throw new RuntimeException("审批奖惩记录失败: " + e.getMessage());
        }
    }
    
    @Override
    public List<RewardPunish> getEmployeeRewardPunish(String archiveId, String startDate, String endDate) {
        Map<String, Object> params = new HashMap<>();
        params.put("archiveId", archiveId);
        params.put("startDate", startDate);
        params.put("endDate", endDate);
        params.put("rpStatus", 2); // 只查询已生效的
        return rewardPunishMapper.selectByArchiveId(params);
    }
    
    @Override
    public List<RewardPunish> getDepartmentRewardPunish(String orgId, String startDate, String endDate) {
        Map<String, Object> params = new HashMap<>();
        params.put("orgId", orgId);
        params.put("startDate", startDate);
        params.put("endDate", endDate);
        params.put("rpStatus", 2); // 只查询已生效的
        return rewardPunishMapper.selectByOrgId(params);
    }
    
    @Override
    public List<RewardPunish> listRewardPunish(Integer type, Integer status, String startDate, String endDate) {
        Map<String, Object> params = new HashMap<>();
        params.put("rpType", type);
        params.put("rpStatus", status);
        params.put("startDate", startDate);
        params.put("endDate", endDate);
        return rewardPunishMapper.selectByCondition(params);
    }
    
    @Override
    public Map<String, Object> getStatistics(String startDate, String endDate) {
        Map<String, Object> params = new HashMap<>();
        params.put("startDate", startDate);
        params.put("endDate", endDate);
        return rewardPunishMapper.selectStatistics(params);
    }
    
    @Override
    public Double getEmployeeMonthlyRewardPunishTotal(String archiveId, String month) {
        List<RewardPunish> rewards = rewardPunishMapper
            .selectEffectiveByMonth(archiveId, month);
        return rewards.stream()
            .mapToDouble(RewardPunish::getRpAmount)
            .sum();
    }
    
    @Override
    public List<RewardPunish> getEffectiveRewardPunish(String archiveId, String month) {
        return rewardPunishMapper.selectEffectiveByMonth(archiveId, month);
    }
}