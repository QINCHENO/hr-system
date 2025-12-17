package com.hrm.mapper;

import com.hrm.entity.PostInfo;
import org.apache.ibatis.annotations.*;
import java.util.List;

@Mapper
public interface PostMapper {
    
    // 插入职位
    @Insert("INSERT INTO t_post_info(post_id, post_name, org_id, create_time) " +
            "VALUES(#{postId}, #{postName}, #{orgId}, #{createTime})")
    int insert(PostInfo postInfo);
    
    // 更新职位
    @Update("UPDATE t_post_info SET post_name = #{postName}, org_id = #{orgId}, " +
            "update_time = #{updateTime} WHERE post_id = #{postId}")
    int update(PostInfo postInfo);
    
    // 删除职位
    @Delete("DELETE FROM t_post_info WHERE post_id = #{postId}")
    int delete(@Param("postId") String postId);
    
    // 根据ID查询
    @Select("SELECT p.*, o.org_name " +
            "FROM t_post_info p " +
            "LEFT JOIN t_org_info o ON p.org_id = o.org_id " +
            "WHERE p.post_id = #{postId}")
    PostInfo selectById(@Param("postId") String postId);
    
    // 查询所有职位
    @Select("SELECT p.*, o.org_name " +
            "FROM t_post_info p " +
            "LEFT JOIN t_org_info o ON p.org_id = o.org_id " +
            "ORDER BY p.create_time DESC")
    List<PostInfo> selectAll();
    
    // 根据机构查询职位
    @Select("SELECT p.*, o.org_name " +
            "FROM t_post_info p " +
            "LEFT JOIN t_org_info o ON p.org_id = o.org_id " +
            "WHERE p.org_id = #{orgId} " +
            "ORDER BY p.post_name")
    List<PostInfo> selectByOrgId(@Param("orgId") String orgId);
    
    // 搜索职位
    @Select("SELECT p.*, o.org_name " +
            "FROM t_post_info p " +
            "LEFT JOIN t_org_info o ON p.org_id = o.org_id " +
            "WHERE p.post_name LIKE CONCAT('%', #{keyword}, '%') " +
            "OR o.org_name LIKE CONCAT('%', #{keyword}, '%') " +
            "ORDER BY p.create_time DESC")
    List<PostInfo> search(@Param("keyword") String keyword);
    
    // 统计机构下的职位数量
    @Select("SELECT COUNT(*) FROM t_post_info WHERE org_id = #{orgId}")
    int countByOrgId(@Param("orgId") String orgId);
    
    // 检查职位是否有员工
    @Select("SELECT COUNT(*) FROM t_employee_archive WHERE post_id = #{postId} AND archive_status = 2")
    int hasEmployees(@Param("postId") String postId);
    
    // 根据职位名称和机构查询
    @Select("SELECT * FROM t_post_info WHERE post_name = #{postName} AND org_id = #{orgId}")
    PostInfo selectByNameAndOrg(@Param("postName") String postName, @Param("orgId") String orgId);
}