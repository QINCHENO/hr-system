package com.hrm.service.impl;

import com.hrm.entity.EmployeeArchive;
import com.hrm.mapper.ArchiveMapper;
import com.hrm.service.ArchiveService;
import com.hrm.util.IdGenerator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ArchiveServiceImpl implements ArchiveService {
    
    @Autowired
    private ArchiveMapper archiveMapper;
    
    private final String uploadDir = "uploads/photos/";
    
    @Override
    @Transactional
    public boolean registerArchive(EmployeeArchive archive) {
        try {
            // 生成档案编号
            String archiveId = IdGenerator.generateArchiveId(archive.getOrgId());
            archive.setArchiveId(archiveId);
            
            // 设置默认值
            archive.setArchiveStatus(1); // 待复核
            archive.setRegistTime(new Date());
            archive.setTransferFlag(0); // 无调动
            
            // 检查身份证号是否已存在
            int count = archiveMapper.countByIdCard(archive.getIdCard());
            if (count > 0) {
                throw new RuntimeException("身份证号已存在");
            }
            
            // 保存到数据库
            int result = archiveMapper.insert(archive);
            return result > 0;
            
        } catch (Exception e) {
            throw new RuntimeException("档案登记失败: " + e.getMessage());
        }
    }
    
    @Override
    public List<EmployeeArchive> getPendingArchives() {
        return archiveMapper.selectByStatus(1);
    }
    
    @Override
    @Transactional
    public boolean reviewArchive(String archiveId, boolean approved, String remark) {
        try {
            EmployeeArchive archive = new EmployeeArchive();
            archive.setArchiveId(archiveId);
            archive.setArchiveStatus(approved ? 2 : 3); // 2-正常，3-已驳回
            archive.setReviewTime(new Date());
            archive.setReviewer("system"); // TODO: 从session获取当前用户
            archive.setUpdateTime(new Date());
            
            if (remark != null && !remark.trim().isEmpty()) {
                // 可以将备注保存到档案的remark字段
            }
            
            int result = archiveMapper.updateStatus(archive);
            return result > 0;
            
        } catch (Exception e) {
            throw new RuntimeException("档案复核失败: " + e.getMessage());
        }
    }
    
    @Override
    public List<EmployeeArchive> listArchives(String orgId, String postId, String startDate, String endDate) {
        Map<String, Object> params = new HashMap<>();
        params.put("orgId", orgId);
        params.put("postId", postId);
        params.put("startDate", startDate);
        params.put("endDate", endDate);
        params.put("archiveStatus", 2); // 只查询正常的档案
        
        return archiveMapper.selectByCondition(params);
    }
    
    @Override
    @Transactional
    public boolean updateArchive(EmployeeArchive archive) {
        try {
            // 更新时设置为待复核状态
            archive.setArchiveStatus(1);
            archive.setUpdateTime(new Date());
            
            int result = archiveMapper.update(archive);
            return result > 0;
            
        } catch (Exception e) {
            throw new RuntimeException("档案更新失败: " + e.getMessage());
        }
    }
    
    @Override
    @Transactional
    public boolean deleteArchive(String archiveId) {
        try {
            // 逻辑删除，设置状态为3（已删除）
            EmployeeArchive archive = new EmployeeArchive();
            archive.setArchiveId(archiveId);
            archive.setArchiveStatus(3);
            archive.setUpdateTime(new Date());
            
            int result = archiveMapper.updateStatus(archive);
            return result > 0;
            
        } catch (Exception e) {
            throw new RuntimeException("档案删除失败: " + e.getMessage());
        }
    }
    
    @Override
    public EmployeeArchive getArchiveById(String archiveId) {
        return archiveMapper.selectById(archiveId);
    }
    
    @Override
    public List<EmployeeArchive> getArchivesByOrg(String orgId) {
        return archiveMapper.selectByOrgId(orgId);
    }
    
    @Override
    public List<EmployeeArchive> getArchivesByPost(String postId) {
        return archiveMapper.selectByPostId(postId);
    }
    
    @Override
    @Transactional
    public boolean restoreArchive(String archiveId) {
        try {
            // 恢复档案，设置状态为2（正常）
            EmployeeArchive archive = new EmployeeArchive();
            archive.setArchiveId(archiveId);
            archive.setArchiveStatus(2);
            archive.setUpdateTime(new Date());
            
            int result = archiveMapper.updateStatus(archive);
            return result > 0;
            
        } catch (Exception e) {
            throw new RuntimeException("档案恢复失败: " + e.getMessage());
        }
    }
    
    @Override
    public String saveEmployeePhoto(String archiveId, MultipartFile file)  {
        // 创建上传目录
        File directory = new File(uploadDir);
        if (!directory.exists()) {
            directory.mkdirs();
        }
        
        // 生成文件名
        String originalFilename = file.getOriginalFilename();
        String fileExtension = originalFilename.substring(originalFilename.lastIndexOf("."));
        String filename = archiveId + fileExtension;
        
        // 保存文件
        Path path = Paths.get(uploadDir + filename);
        try {
            Files.copy(file.getInputStream(), path);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        // 更新档案中的照片路径
        EmployeeArchive archive = new EmployeeArchive();
        archive.setArchiveId(archiveId);
        archive.setPhotoUrl("/" + uploadDir + filename);
        archive.setUpdateTime(new Date());
        
        archiveMapper.update(archive);
        
        return "/" + uploadDir + filename;
    }
    
    @Override
    public Map<String, Object> getArchiveStatistics() {
        return archiveMapper.selectStatistics();
    }
    
    @Override
    public List<EmployeeArchive> searchArchives(String keyword) {
        Map<String, Object> params = new HashMap<>();
        params.put("keyword", keyword);
        params.put("archiveStatus", 2); // 只查询正常的档案
        return archiveMapper.selectByCondition(params);
    }
    
    @Override
    public byte[] exportArchives(List<EmployeeArchive> archives) {
        // TODO: 实现Excel导出逻辑
        return new byte[0];
    }
}