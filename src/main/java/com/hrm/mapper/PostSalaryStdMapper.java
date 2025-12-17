package com.hrm.mapper;

import com.hrm.entity.PostSalaryStd;
import org.apache.ibatis.annotations.*;
import java.util.Date;
import java.util.List;

@Mapper
public interface PostSalaryStdMapper {
    
    // 插入关联
    @Insert("INSERT INTO t_post_salary_std(post_std_id, post_id, title, salary_std_id, effective_time, create_time) " +
            "VALUES(#{postStdId}, #{postId}, #{title}, #{salaryStdId}, #{effectiveTime}, #{createTime})")
    int insert(PostSalaryStd postSalaryStd);
    
    // 更新失效时间
    @Update("UPDATE t_post_salary_std SET invalid_time = #{invalidTime} " +
            "WHERE post_std_id = #{postStdId}")
    int updateInvalidTime(@Param("postStdId") String postStdId, @Param("invalidTime") Date invalidTime);
    
    // 根据职位和职称查询当前有效的薪酬标准
    @Select("SELECT p.*, s.salary_std_name " +
            "FROM t_post_salary_std p " +
            "LEFT JOIN t_salary_standard s ON p.salary_std_id = s.salary_std_id " +
            "WHERE p.post_id = #{postId} AND p.title = #{title} " +
            "AND p.effective_time &lt;= NOW() " +
            "AND (p.invalid_time IS NULL OR p.invalid_time &gt; NOW()) " +
            "ORDER BY p.effective_time DESC LIMIT 1")
    PostSalaryStd selectCurrentByPostAndTitle(@Param("postId") String postId, @Param("title") Integer title);
    
    // 根据职位查询所有关联
    @Select("SELECT p.*, s.salary_std_name " +
            "FROM t_post_salary_std p " +
            "LEFT JOIN t_salary_standard s ON p.salary_std_id = s.salary_std_id " +
            "WHERE p.post_id = #{postId} " +
            "ORDER BY p.effective_time DESC")
    List<PostSalaryStd> selectByPostId(@Param("postId") String postId);
    
    // 根据薪酬标准查询关联
    @Select("SELECT p.*, pt.post_name, s.salary_std_name " +
            "FROM t_post_salary_std p " +
            "LEFT JOIN t_post_info pt ON p.post_id = pt.post_id " +
            "LEFT JOIN t_salary_standard s ON p.salary_std_id = s.salary_std_id " +
            "WHERE p.salary_std_id = #{stdId} " +
            "ORDER BY p.effective_time DESC")
    List<PostSalaryStd> selectByStdId(@Param("stdId") String stdId);
    
    // 检查关联是否存在
    @Select("SELECT COUNT(*) FROM t_post_salary_std " +
            "WHERE post_id = #{postId} AND title = #{title} " +
            "AND (invalid_time IS NULL OR invalid_time &gt; NOW())")
    int existsActive(@Param("postId") String postId, @Param("title") Integer title);
    
    // 失效旧的关联
    @Update("UPDATE t_post_salary_std SET invalid_time = NOW() " +
            "WHERE post_id = #{postId} AND title = #{title} " +
            "AND invalid_time IS NULL")
    int invalidateOld(@Param("postId") String postId, @Param("title") Integer title);
}