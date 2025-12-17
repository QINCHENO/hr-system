package com.hrm.service;

import com.hrm.entity.OrgInfo;

import java.util.List;
import java.util.Map;

public interface OrgService {
    
    /**
     * 添加机构
     */
    boolean addOrg(OrgInfo orgInfo);
    
    /**
     * 更新机构
     */
    boolean updateOrg(OrgInfo orgInfo);
    
    /**
     * 删除机构
     */
    boolean deleteOrg(String orgId);
    
    /**
     * 根据ID获取机构
     */
    OrgInfo getOrgById(String orgId);
    
    /**
     * 获取所有机构
     */
    List<OrgInfo> getAllOrgs();
    
    /**
     * 根据层级获取机构
     */
    List<OrgInfo> getOrgsByLevel(Integer level);
    
    /**
     * 根据父机构获取子机构
     */
    List<OrgInfo> getChildrenOrgs(String parentOrgId);
    
    /**
     * 获取机构树
     */
    List<OrgInfo> getOrgTree();
    
    /**
     * 搜索机构
     */
    List<OrgInfo> searchOrgs(String keyword);
    
    /**
     * 获取机构统计信息
     */
    Map<String, Object> getOrgStatistics();
    
    /**
     * 检查机构是否可以删除
     */
    boolean canDeleteOrg(String orgId);
    
    /**
     * 生成机构编号
     */
    String generateOrgId(Integer level, String parentOrgId);
}