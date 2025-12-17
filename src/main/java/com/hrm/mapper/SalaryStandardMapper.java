package com.hrm.mapper;

import com.hrm.entity.SalaryStandard;
import org.apache.ibatis.annotations.*;
import java.util.List;
import java.util.Map;

@Mapper
public interface SalaryStandardMapper {
    
    // 插入薪酬标准
    @Insert("INSERT INTO t_salary_standard(" +
            "salary_std_id, salary_std_name, maker, registrant, regist_time, " +
            "post_id, attendance_rule, rp_rule, std_status) " +
            "VALUES(" +
            "#{salaryStdId}, #{salaryStdName}, #{maker}, #{registrant}, #{registTime}, " +
            "#{postId}, #{attendanceRule}, #{rpRule}, #{stdStatus})")
    int insert(SalaryStandard standard);
    
    // 更新薪酬标准
    @Update("<script>" +
            "UPDATE t_salary_standard SET " +
            "<if test='salaryStdName != null'>salary_std_name = #{salaryStdName},</if>" +
            "<if test='maker != null'>maker = #{maker},</if>" +
            "<if test='postId != null'>post_id = #{postId},</if>" +
            "<if test='attendanceRule != null'>attendance_rule = #{attendanceRule},</if>" +
            "<if test='rpRule != null'>rp_rule = #{rpRule},</if>" +
            "<if test='stdStatus != null'>std_status = #{stdStatus},</if>" +
            "<if test='reviewer != null'>reviewer = #{reviewer},</if>" +
            "<if test='reviewTime != null'>review_time = #{reviewTime},</if>" +
            "<if test='reviewRemark != null'>review_remark = #{reviewRemark},</if>" +
            "<if test='updateTime != null'>update_time = #{updateTime},</if>" +
            "salary_std_id = #{salaryStdId} " +
            "WHERE salary_std_id = #{salaryStdId}" +
            "</script>")
    int update(SalaryStandard standard);
    
    // 根据ID查询
    @Select("SELECT s.*, p.post_name " +
            "FROM t_salary_standard s " +
            "LEFT JOIN t_post_info p ON s.post_id = p.post_id " +
            "WHERE s.salary_std_id = #{stdId}")
    SalaryStandard selectById(@Param("stdId") String stdId);
    
    // 根据状态查询
    @Select("SELECT s.*, p.post_name " +
            "FROM t_salary_standard s " +
            "LEFT JOIN t_post_info p ON s.post_id = p.post_id " +
            "WHERE s.std_status = #{status} " +
            "ORDER BY s.regist_time DESC")
    List<SalaryStandard> selectByStatus(@Param("status") Integer status);
    
    // 条件查询
    @Select("<script>" +
            "SELECT s.*, p.post_name " +
            "FROM t_salary_standard s " +
            "LEFT JOIN t_post_info p ON s.post_id = p.post_id " +
            "WHERE 1=1 " +
            "<if test='keyword != null and keyword != \"\"'> " +
            "   AND (s.salary_std_name LIKE CONCAT('%', #{keyword}, '%') " +
            "        OR s.maker LIKE CONCAT('%', #{keyword}, '%') " +
            "        OR s.registrant LIKE CONCAT('%', #{keyword}, '%')) " +
            "</if>" +
            "<if test='postId != null and postId != \"\"'> AND s.post_id = #{postId} </if>" +
            "<if test='status != null'> AND s.std_status = #{status} </if>" +
            "<if test='startDate != null and startDate != \"\"'> AND DATE(s.regist_time) &gt;= #{startDate} </if>" +
            "<if test='endDate != null and endDate != \"\"'> AND DATE(s.regist_time) &lt;= #{endDate} </if>" +
            "ORDER BY s.regist_time DESC" +
            "</script>")
    List<SalaryStandard> selectByCondition(Map<String, Object> params);
    
    // 根据职位查询
    @Select("SELECT s.*, p.post_name " +
            "FROM t_salary_standard s " +
            "LEFT JOIN t_post_info p ON s.post_id = p.post_id " +
            "WHERE s.post_id = #{postId} AND s.std_status = 2 " +
            "ORDER BY s.regist_time DESC")
    List<SalaryStandard> selectByPostId(@Param("postId") String postId);
    
    // 删除薪酬标准
    @Delete("DELETE FROM t_salary_standard WHERE salary_std_id = #{stdId}")
    int delete(@Param("stdId") String stdId);
    
    // 检查是否有关联的岗位
    @Select("SELECT COUNT(*) FROM t_post_salary_std WHERE salary_std_id = #{stdId}")
    int hasLinkedPosts(@Param("stdId") String stdId);
    
    // 获取薪酬标准统计
    @Select("SELECT " +
            "COUNT(*) as total, " +
            "SUM(CASE WHEN std_status = 1 THEN 1 ELSE 0 END) as pending, " +
            "SUM(CASE WHEN std_status = 2 THEN 1 ELSE 0 END) as approved, " +
            "SUM(CASE WHEN std_status = 3 THEN 1 ELSE 0 END) as rejected " +
            "FROM t_salary_standard")
    Map<String, Object> selectStatistics();
}