package com.hrm.mapper;

import com.hrm.entity.RewardPunish;
import org.apache.ibatis.annotations.*;
import java.util.List;
import java.util.Map;

@Mapper
public interface RewardPunishMapper {
    
    // 插入奖惩记录
    @Insert("INSERT INTO t_reward_punish(" +
            "rp_id, archive_id, rp_type, rp_reason, rp_amount, " +
            "rp_date, rp_status, creator, create_time) " +
            "VALUES(" +
            "#{rpId}, #{archiveId}, #{rpType}, #{rpReason}, #{rpAmount}, " +
            "#{rpDate}, #{rpStatus}, #{creator}, #{createTime})")
    int insert(RewardPunish rewardPunish);
    
    // 更新奖惩记录
    @Update("<script>" +
            "UPDATE t_reward_punish SET " +
            "<if test='rpReason != null'>rp_reason = #{rpReason},</if>" +
            "<if test='rpAmount != null'>rp_amount = #{rpAmount},</if>" +
            "<if test='rpDate != null'>rp_date = #{rpDate},</if>" +
            "<if test='rpStatus != null'>rp_status = #{rpStatus},</if>" +
            "<if test='updateTime != null'>update_time = #{updateTime},</if>" +
            "rp_id = #{rpId} " +
            "WHERE rp_id = #{rpId}" +
            "</script>")
    int update(RewardPunish rewardPunish);
    
    // 根据ID查询
    @Select("SELECT r.*, e.emp_name " +
            "FROM t_reward_punish r " +
            "LEFT JOIN t_employee_archive e ON r.archive_id = e.archive_id " +
            "WHERE r.rp_id = #{rpId}")
    RewardPunish selectById(@Param("rpId") String rpId);
    
    // 根据状态查询
    @Select("SELECT r.*, e.emp_name " +
            "FROM t_reward_punish r " +
            "LEFT JOIN t_employee_archive e ON r.archive_id = e.archive_id " +
            "WHERE r.rp_status = #{status} " +
            "ORDER BY r.create_time DESC")
    List<RewardPunish> selectByStatus(@Param("status") Integer status);
    
    // 查询员工奖惩记录
    @Select("<script>" +
            "SELECT r.*, e.emp_name " +
            "FROM t_reward_punish r " +
            "LEFT JOIN t_employee_archive e ON r.archive_id = e.archive_id " +
            "WHERE r.archive_id = #{archiveId} " +
            "<if test='startDate != null and startDate != \"\"'> AND r.rp_date &gt;= #{startDate} </if>" +
            "<if test='endDate != null and endDate != \"\"'> AND r.rp_date &lt;= #{endDate} </if>" +
            "<if test='rpStatus != null'> AND r.rp_status = #{rpStatus} </if>" +
            "ORDER BY r.rp_date DESC" +
            "</script>")
    List<RewardPunish> selectByArchiveId(Map<String, Object> params);
    
    // 查询部门奖惩记录
    @Select("<script>" +
            "SELECT r.*, e.emp_name " +
            "FROM t_reward_punish r " +
            "LEFT JOIN t_employee_archive e ON r.archive_id = e.archive_id " +
            "WHERE e.org_id = #{orgId} " +
            "<if test='startDate != null and startDate != \"\"'> AND r.rp_date &gt;= #{startDate} </if>" +
            "<if test='endDate != null and endDate != \"\"'> AND r.rp_date &lt;= #{endDate} </if>" +
            "<if test='rpStatus != null'> AND r.rp_status = #{rpStatus} </if>" +
            "ORDER BY r.rp_date DESC" +
            "</script>")
    List<RewardPunish> selectByOrgId(Map<String, Object> params);
    
    // 条件查询
    @Select("<script>" +
            "SELECT r.*, e.emp_name " +
            "FROM t_reward_punish r " +
            "LEFT JOIN t_employee_archive e ON r.archive_id = e.archive_id " +
            "WHERE 1=1 " +
            "<if test='rpType != null'> AND r.rp_type = #{rpType} </if>" +
            "<if test='rpStatus != null'> AND r.rp_status = #{rpStatus} </if>" +
            "<if test='startDate != null and startDate != \"\"'> AND r.rp_date &gt;= #{startDate} </if>" +
            "<if test='endDate != null and endDate != \"\"'> AND r.rp_date &lt;= #{endDate} </if>" +
            "<if test='keyword != null and keyword != \"\"'> " +
            "   AND (r.rp_reason LIKE CONCAT('%', #{keyword}, '%') " +
            "        OR e.emp_name LIKE CONCAT('%', #{keyword}, '%')) " +
            "</if>" +
            "ORDER BY r.rp_date DESC" +
            "</script>")
    List<RewardPunish> selectByCondition(Map<String, Object> params);
    
    // 查询生效的奖惩记录
    @Select("SELECT r.*, e.emp_name " +
            "FROM t_reward_punish r " +
            "LEFT JOIN t_employee_archive e ON r.archive_id = e.archive_id " +
            "WHERE r.rp_status = 2 " +
            "AND DATE_FORMAT(r.rp_date, '%Y-%m') = #{month} " +
            "AND r.archive_id = #{archiveId}")
    List<RewardPunish> selectEffectiveByMonth(@Param("archiveId") String archiveId, @Param("month") String month);
    
    // 删除奖惩记录
    @Delete("DELETE FROM t_reward_punish WHERE rp_id = #{rpId}")
    int delete(@Param("rpId") String rpId);
    
    // 获取奖惩统计
    @Select("<script>" +
            "SELECT " +
            "COUNT(*) as total, " +
            "SUM(CASE WHEN rp_type = 1 THEN 1 ELSE 0 END) as reward_count, " +
            "SUM(CASE WHEN rp_type = 2 THEN 1 ELSE 0 END) as punish_count, " +
            "SUM(CASE WHEN rp_type = 1 THEN rp_amount ELSE 0 END) as reward_amount, " +
            "SUM(CASE WHEN rp_type = 2 THEN rp_amount ELSE 0 END) as punish_amount " +
            "FROM t_reward_punish " +
            "WHERE rp_status = 2 " +
            "<if test='startDate != null and startDate != \"\"'> AND rp_date &gt;= #{startDate} </if>" +
            "<if test='endDate != null and endDate != \"\"'> AND rp_date &lt;= #{endDate} </if>" +
            "</script>")
    Map<String, Object> selectStatistics(Map<String, Object> params);
}