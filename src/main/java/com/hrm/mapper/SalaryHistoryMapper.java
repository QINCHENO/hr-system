package com.hrm.mapper;

import com.hrm.entity.SalaryHistory;
import org.apache.ibatis.annotations.*;
import java.util.List;
import java.util.Map;

@Mapper
public interface SalaryHistoryMapper {
    
    // 插入薪资历史记录
    @Insert("INSERT INTO t_salary_history(" +
            "history_id, archive_id, change_type, original_content, " +
            "new_content, change_reason, change_time, operator) " +
            "VALUES(" +
            "#{historyId}, #{archiveId}, #{changeType}, #{originalContent}, " +
            "#{newContent}, #{changeReason}, #{changeTime}, #{operator})")
    int insert(SalaryHistory history);
    
    // 查询员工薪资历史
    @Select("<script>" +
            "SELECT h.*, e.emp_name " +
            "FROM t_salary_history h " +
            "LEFT JOIN t_employee_archive e ON h.archive_id = e.archive_id " +
            "WHERE h.archive_id = #{archiveId} " +
            "<if test='changeType != null'> AND h.change_type = #{changeType} </if>" +
            "<if test='startTime != null and startTime != \"\"'> AND h.change_time &gt;= #{startTime} </if>" +
            "<if test='endTime != null and endTime != \"\"'> AND h.change_time &lt;= #{endTime} </if>" +
            "ORDER BY h.change_time DESC" +
            "</script>")
    List<SalaryHistory> selectByArchiveId(Map<String, Object> params);
    
    // 查询所有薪资历史
    @Select("<script>" +
            "SELECT h.*, e.emp_name " +
            "FROM t_salary_history h " +
            "LEFT JOIN t_employee_archive e ON h.archive_id = e.archive_id " +
            "WHERE 1=1 " +
            "<if test='changeType != null'> AND h.change_type = #{changeType} </if>" +
            "<if test='startTime != null and startTime != \"\"'> AND h.change_time &gt;= #{startTime} </if>" +
            "<if test='endTime != null and endTime != \"\"'> AND h.change_time &lt;= #{endTime} </if>" +
            "<if test='keyword != null and keyword != \"\"'> " +
            "   AND (e.emp_name LIKE CONCAT('%', #{keyword}, '%') " +
            "        OR h.change_reason LIKE CONCAT('%', #{keyword}, '%')) " +
            "</if>" +
            "ORDER BY h.change_time DESC" +
            "</script>")
    List<SalaryHistory> selectAll(Map<String, Object> params);
    
    // 根据ID查询
    @Select("SELECT h.*, e.emp_name " +
            "FROM t_salary_history h " +
            "LEFT JOIN t_employee_archive e ON h.archive_id = e.archive_id " +
            "WHERE h.history_id = #{historyId}")
    SalaryHistory selectById(@Param("historyId") String historyId);
    
    // 删除历史记录
    @Delete("DELETE FROM t_salary_history WHERE history_id = #{historyId}")
    int delete(@Param("historyId") String historyId);
}