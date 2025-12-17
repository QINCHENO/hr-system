package com.hrm.service.impl;

import com.hrm.entity.OrgInfo;
import com.hrm.mapper.OrgMapper;
import com.hrm.service.OrgService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class OrgServiceImpl implements OrgService {
    
    @Autowired
    private OrgMapper orgMapper;
    
    @Override
    @Transactional
    public boolean addOrg(OrgInfo orgInfo) {
        try {
            // 生成机构编号
            String orgId = generateOrgId(orgInfo.getOrgLevel(), orgInfo.getParentOrgId());
            orgInfo.setOrgId(orgId);
            orgInfo.setCreateTime(new Date());
            
            int result = orgMapper.insert(orgInfo);
            return result > 0;
        } catch (Exception e) {
            throw new RuntimeException("添加机构失败: " + e.getMessage());
        }
    }
    
    @Override
    @Transactional
    public boolean updateOrg(OrgInfo orgInfo) {
        try {
            orgInfo.setUpdateTime(new Date());
            int result = orgMapper.update(orgInfo);
            return result > 0;
        } catch (Exception e) {
            throw new RuntimeException("更新机构失败: " + e.getMessage());
        }
    }
    
    @Override
    @Transactional
    public boolean deleteOrg(String orgId) {
        try {
            // 检查是否可以删除
            if (!canDeleteOrg(orgId)) {
                throw new RuntimeException("该机构下有子机构或员工，不能删除");
            }
            
            int result = orgMapper.delete(orgId);
            return result > 0;
        } catch (Exception e) {
            throw new RuntimeException("删除机构失败: " + e.getMessage());
        }
    }
    
    @Override
    public OrgInfo getOrgById(String orgId) {
        return orgMapper.selectById(orgId);
    }
    
    @Override
    public List<OrgInfo> getAllOrgs() {
        return orgMapper.selectAll();
    }
    
    @Override
    public List<OrgInfo> getOrgsByLevel(Integer level) {
        return orgMapper.selectByLevel(level);
    }
    
    @Override
    public List<OrgInfo> getChildrenOrgs(String parentOrgId) {
        return orgMapper.selectByParentId(parentOrgId);
    }
    
    @Override
    public List<OrgInfo> getOrgTree() {
        return orgMapper.selectOrgTree();
    }
    
    @Override
    public List<OrgInfo> searchOrgs(String keyword) {
        return orgMapper.search(keyword);
    }
    
    @Override
    public Map<String, Object> getOrgStatistics() {
        Map<String, Object> stats = new HashMap<>();
        List<Map<String, Object>> orgStats = orgMapper.selectOrgStatistics();
        if (!orgStats.isEmpty()) {
            stats = orgStats.get(0);
        }
        return stats;
    }
    
    @Override
    public boolean canDeleteOrg(String orgId) {
        // 检查是否有子机构
        int childrenCount = orgMapper.hasChildren(orgId);
        if (childrenCount > 0) {
            return false;
        }
        
        // 检查机构下是否有员工
        int employeeCount = orgMapper.hasEmployees(orgId);
        return employeeCount == 0;
    }
    
    @Override
    public String generateOrgId(Integer level, String parentOrgId) {
        // 一级机构：01, 02, 03...
        // 二级机构：0101, 0102, 0201...
        // 三级机构：010101, 010102...
        
        if (level == 1) {
            // 生成一级机构编号
            List<OrgInfo> level1Orgs = orgMapper.selectByLevel(1);
            int nextNum = level1Orgs.size() + 1;
            return String.format("%02d", nextNum);
        } else if (level == 2) {
            // 生成二级机构编号：父机构编号 + 两位序号
            List<OrgInfo> children = orgMapper.selectByParentId(parentOrgId);
            int nextNum = children.size() + 1;
            return parentOrgId + String.format("%02d", nextNum);
        } else if (level == 3) {
            // 生成三级机构编号：父机构编号 + 两位序号
            List<OrgInfo> children = orgMapper.selectByParentId(parentOrgId);
            int nextNum = children.size() + 1;
            return parentOrgId + String.format("%02d", nextNum);
        }
        
        throw new IllegalArgumentException("无效的机构层级: " + level);
    }
}