package com.hrm.service;

import com.hrm.entity.PostInfo;

import java.util.List;

public interface PostService {
    
    /**
     * 添加职位
     */
    boolean addPost(PostInfo postInfo);
    
    /**
     * 更新职位
     */
    boolean updatePost(PostInfo postInfo);
    
    /**
     * 删除职位
     */
    boolean deletePost(String postId);
    
    /**
     * 根据ID获取职位
     */
    PostInfo getPostById(String postId);
    
    /**
     * 获取所有职位
     */
    List<PostInfo> getAllPosts();
    
    /**
     * 根据机构ID获取职位列表
     */
    List<PostInfo> getPostsByOrgId(String orgId);
    
    /**
     * 根据职位名称搜索
     */
    List<PostInfo> searchPostsByName(String postName);
    
    /**
     * 生成职位ID
     */
    String generatePostId(String orgId);
    
    /**
     * 检查职位是否可以删除
     */
    boolean canDeletePost(String postId);
}