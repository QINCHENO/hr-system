package com.hrm.mapper;

import com.hrm.entity.EmployeeArchive;
import org.apache.ibatis.annotations.*;
import java.util.List;
import java.util.Map;

@Mapper
public interface ArchiveMapper {
    
    // 插入档案
    @Insert("INSERT INTO t_employee_archive(" +
            "archive_id, emp_name, gender, id_card, org_id, post_id, title, " +
            "transfer_flag, email, phone, mobile, address, zip_code, nationality, " +
            "birth_place, birth_date, nation, religion, political_status, age, " +
            "education, hobby, resume, family_relation, remark, registrant, " +
            "regist_time, archive_status, photo_url) " +
            "VALUES(" +
            "#{archiveId}, #{empName}, #{gender}, #{idCard}, #{orgId}, #{postId}, #{title}, " +
            "#{transferFlag}, #{email}, #{phone}, #{mobile}, #{address}, #{zipCode}, #{nationality}, " +
            "#{birthPlace}, #{birthDate}, #{nation}, #{religion}, #{politicalStatus}, #{age}, " +
            "#{education}, #{hobby}, #{resume}, #{familyRelation}, #{remark}, #{registrant}, " +
            "#{registTime}, #{archiveStatus}, #{photoUrl})")
    int insert(EmployeeArchive archive);
    
    // 更新档案
    @Update("<script>" +
            "UPDATE t_employee_archive SET " +
            "<if test='empName != null'>emp_name = #{empName},</if>" +
            "<if test='gender != null'>gender = #{gender},</if>" +
            "<if test='title != null'>title = #{title},</if>" +
            "<if test='email != null'>email = #{email},</if>" +
            "<if test='phone != null'>phone = #{phone},</if>" +
            "<if test='mobile != null'>mobile = #{mobile},</if>" +
            "<if test='address != null'>address = #{address},</if>" +
            "<if test='birthDate != null'>birth_date = #{birthDate},</if>" +
            "<if test='education != null'>education = #{education},</if>" +
            "<if test='archiveStatus != null'>archive_status = #{archiveStatus},</if>" +
            "<if test='reviewer != null'>reviewer = #{reviewer},</if>" +
            "<if test='reviewTime != null'>review_time = #{reviewTime},</if>" +
            "<if test='updateTime != null'>update_time = #{updateTime},</if>" +
            "<if test='photoUrl != null'>photo_url = #{photoUrl},</if>" +
            "archive_id = #{archiveId} " +
            "WHERE archive_id = #{archiveId}" +
            "</script>")
    int update(EmployeeArchive archive);
    
    // 更新档案状态
    @Update("UPDATE t_employee_archive SET " +
            "archive_status = #{archiveStatus}, " +
            "reviewer = #{reviewer}, " +
            "review_time = #{reviewTime}, " +
            "update_time = #{updateTime} " +
            "WHERE archive_id = #{archiveId}")
    int updateStatus(EmployeeArchive archive);
    
    // 根据ID查询
    @Select("SELECT a.*, o.org_name, p.post_name " +
            "FROM t_employee_archive a " +
            "LEFT JOIN t_org_info o ON a.org_id = o.org_id " +
            "LEFT JOIN t_post_info p ON a.post_id = p.post_id " +
            "WHERE a.archive_id = #{archiveId}")
    EmployeeArchive selectById(@Param("archiveId") String archiveId);
    
    // 根据状态查询
    @Select("SELECT a.*, o.org_name, p.post_name " +
            "FROM t_employee_archive a " +
            "LEFT JOIN t_org_info o ON a.org_id = o.org_id " +
            "LEFT JOIN t_post_info p ON a.post_id = p.post_id " +
            "WHERE a.archive_status = #{status} " +
            "ORDER BY a.regist_time DESC")
    List<EmployeeArchive> selectByStatus(@Param("status") Integer status);
    
    // 条件查询
    @Select("<script>" +
            "SELECT a.*, o.org_name, p.post_name " +
            "FROM t_employee_archive a " +
            "LEFT JOIN t_org_info o ON a.org_id = o.org_id " +
            "LEFT JOIN t_post_info p ON a.post_id = p.post_id " +
            "WHERE 1=1 " +
            "<if test='orgId != null and orgId != \"\"'> AND a.org_id = #{orgId} </if>" +
            "<if test='postId != null and postId != \"\"'> AND a.post_id = #{postId} </if>" +
            "<if test='archiveStatus != null'> AND a.archive_status = #{archiveStatus} </if>" +
            "<if test='startDate != null and startDate != \"\"'> AND DATE(a.regist_time) &gt;= #{startDate} </if>" +
            "<if test='endDate != null and endDate != \"\"'> AND DATE(a.regist_time) &lt;= #{endDate} </if>" +
            "<if test='keyword != null and keyword != \"\"'> " +
            "   AND (a.emp_name LIKE CONCAT('%', #{keyword}, '%') " +
            "        OR a.id_card LIKE CONCAT('%', #{keyword}, '%')) " +
            "</if>" +
            "ORDER BY a.regist_time DESC" +
            "</script>")
    List<EmployeeArchive> selectByCondition(Map<String, Object> params);
    
    // 根据机构查询
    @Select("SELECT a.*, o.org_name, p.post_name " +
            "FROM t_employee_archive a " +
            "LEFT JOIN t_org_info o ON a.org_id = o.org_id " +
            "LEFT JOIN t_post_info p ON a.post_id = p.post_id " +
            "WHERE a.org_id = #{orgId} AND a.archive_status = 2 " +
            "ORDER BY a.emp_name")
    List<EmployeeArchive> selectByOrgId(@Param("orgId") String orgId);
    
    // 根据职位查询
    @Select("SELECT a.*, o.org_name, p.post_name " +
            "FROM t_employee_archive a " +
            "LEFT JOIN t_org_info o ON a.org_id = o.org_id " +
            "LEFT JOIN t_post_info p ON a.post_id = p.post_id " +
            "WHERE a.post_id = #{postId} AND a.archive_status = 2 " +
            "ORDER BY a.emp_name")
    List<EmployeeArchive> selectByPostId(@Param("postId") String postId);
    
    // 检查身份证号是否存在
    @Select("SELECT COUNT(*) FROM t_employee_archive WHERE id_card = #{idCard}")
    int countByIdCard(@Param("idCard") String idCard);
    
    // 获取机构下的档案数量
    @Select("SELECT COUNT(*) FROM t_employee_archive WHERE org_id = #{orgId} AND archive_status = 2")
    int countByOrgId(@Param("orgId") String orgId);
    
    // 获取档案统计信息
    @Select("SELECT " +
            "COUNT(*) as total, " +
            "SUM(CASE WHEN archive_status = 1 THEN 1 ELSE 0 END) as pending, " +
            "SUM(CASE WHEN archive_status = 2 THEN 1 ELSE 0 END) as normal, " +
            "SUM(CASE WHEN archive_status = 3 THEN 1 ELSE 0 END) as deleted " +
            "FROM t_employee_archive")
    Map<String, Object> selectStatistics();
    
    // 根据身份证号查询
    @Select("SELECT * FROM t_employee_archive WHERE id_card = #{idCard}")
    EmployeeArchive selectByIdCard(@Param("idCard") String idCard);
}