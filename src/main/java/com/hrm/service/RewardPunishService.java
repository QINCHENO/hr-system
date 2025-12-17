package com.hrm.service;

import com.hrm.entity.RewardPunish;

import java.util.List;
import java.util.Map;

public interface RewardPunishService {
    
    /**
     * 创建奖惩记录
     */
    boolean createRewardPunish(RewardPunish rewardPunish);
    
    /**
     * 更新奖惩记录
     */
    boolean updateRewardPunish(RewardPunish rewardPunish);
    
    /**
     * 删除奖惩记录
     */
    boolean deleteRewardPunish(String rpId);
    
    /**
     * 获取待审批的奖惩记录
     */
    List<RewardPunish> getPendingRewardPunish();
    
    /**
     * 审批奖惩记录
     */
    boolean approveRewardPunish(String rpId, boolean approved, String remark);
    
    /**
     * 查询员工奖惩记录
     */
    List<RewardPunish> getEmployeeRewardPunish(String archiveId, String startDate, String endDate);
    
    /**
     * 查询部门奖惩记录
     */
    List<RewardPunish> getDepartmentRewardPunish(String orgId, String startDate, String endDate);
    
    /**
     * 查询所有奖惩记录
     */
    List<RewardPunish> listRewardPunish(Integer type, Integer status, String startDate, String endDate);
    
    /**
     * 获取奖惩统计
     */
    Map<String, Object> getStatistics(String startDate, String endDate);
    
    /**
     * 获取员工月度奖惩总额
     */
    Double getEmployeeMonthlyRewardPunishTotal(String archiveId, String month);
    
    /**
     * 获取生效的奖惩记录
     */
    List<RewardPunish> getEffectiveRewardPunish(String archiveId, String month);
}