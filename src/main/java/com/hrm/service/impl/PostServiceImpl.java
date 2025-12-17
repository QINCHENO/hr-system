package com.hrm.service.impl;

import com.hrm.entity.PostInfo;
import com.hrm.mapper.PostMapper;
import com.hrm.service.PostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;

@Service
public class PostServiceImpl implements PostService {
    
    @Autowired
    private PostMapper postMapper;
    
    @Override
    @Transactional
    public boolean addPost(PostInfo postInfo) {
        try {
            // 生成职位ID
            String postId = generatePostId(postInfo.getOrgId());
            postInfo.setPostId(postId);
            postInfo.setCreateTime(new Date());
            
            // 检查职位名称是否重复
            PostInfo existing = postMapper.selectByNameAndOrg(postInfo.getPostName(), postInfo.getOrgId());
            if (existing != null) {
                throw new RuntimeException("该机构下已存在相同职位名称");
            }
            
            int result = postMapper.insert(postInfo);
            return result > 0;
        } catch (Exception e) {
            throw new RuntimeException("添加职位失败: " + e.getMessage());
        }
    }
    
    @Override
    @Transactional
    public boolean updatePost(PostInfo postInfo) {
        try {
            postInfo.setUpdateTime(new Date());
            int result = postMapper.update(postInfo);
            return result > 0;
        } catch (Exception e) {
            throw new RuntimeException("更新职位失败: " + e.getMessage());
        }
    }
    
    @Override
    @Transactional
    public boolean deletePost(String postId) {
        try {
            // 检查是否可以删除
            if (!canDeletePost(postId)) {
                throw new RuntimeException("该职位下有员工，不能删除");
            }
            
            int result = postMapper.delete(postId);
            return result > 0;
        } catch (Exception e) {
            throw new RuntimeException("删除职位失败: " + e.getMessage());
        }
    }
    
    @Override
    public PostInfo getPostById(String postId) {
        return postMapper.selectById(postId);
    }
    
    @Override
    public List<PostInfo> getAllPosts() {
        return postMapper.selectAll();
    }
    
    @Override
    public List<PostInfo> getPostsByOrgId(String orgId) {
        return postMapper.selectByOrgId(orgId);
    }
    
    @Override
    public List<PostInfo> searchPostsByName(String postName) {
        return postMapper.search(postName);
    }
    
    @Override
    public String generatePostId(String orgId) {
        // 获取该机构下已有职位数量
        int count = postMapper.countByOrgId(orgId);
        // 生成3位序号（001开始）
        String seq = String.format("%03d", count + 1);
        // 组合成职位ID：机构编号 + 序号
        return orgId + seq;
    }
    
    @Override
    public boolean canDeletePost(String postId) {
        // 检查职位下是否有员工
        int employeeCount = postMapper.hasEmployees(postId);
        return employeeCount == 0;
    }
}