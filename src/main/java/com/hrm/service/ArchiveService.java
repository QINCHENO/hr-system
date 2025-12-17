package com.hrm.service;

import com.hrm.entity.EmployeeArchive;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Map;

public interface ArchiveService {
    
    /**
     * 登记档案
     */
    boolean registerArchive(EmployeeArchive archive);
    
    /**
     * 获取待复核档案列表
     */
    List<EmployeeArchive> getPendingArchives();
    
    /**
     * 复核档案
     */
    boolean reviewArchive(String archiveId, boolean approved, String remark);
    
    /**
     * 查询档案列表
     */
    List<EmployeeArchive> listArchives(String orgId, String postId, String startDate, String endDate);
    
    /**
     * 更新档案
     */
    boolean updateArchive(EmployeeArchive archive);
    
    /**
     * 删除档案（逻辑删除）
     */
    boolean deleteArchive(String archiveId);
    
    /**
     * 根据ID获取档案详情
     */
    EmployeeArchive getArchiveById(String archiveId);
    
    /**
     * 根据机构查询档案
     */
    List<EmployeeArchive> getArchivesByOrg(String orgId);
    
    /**
     * 根据职位查询档案
     */
    List<EmployeeArchive> getArchivesByPost(String postId);
    
    /**
     * 恢复已删除的档案
     */
    boolean restoreArchive(String archiveId);
    
    /**
     * 保存员工照片
     */
    String saveEmployeePhoto(String archiveId, MultipartFile file);
    
    /**
     * 获取档案统计信息
     */
    Map<String, Object> getArchiveStatistics();
    
    /**
     * 搜索档案
     */
    List<EmployeeArchive> searchArchives(String keyword);
    
    /**
     * 导出档案数据
     */
    byte[] exportArchives(List<EmployeeArchive> archives);
}