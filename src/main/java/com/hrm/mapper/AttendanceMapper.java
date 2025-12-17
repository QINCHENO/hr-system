package com.hrm.mapper;

import com.hrm.entity.AttendanceInfo;
import org.apache.ibatis.annotations.*;
import java.util.List;
import java.util.Map;

@Mapper
public interface AttendanceMapper {
    
    // 插入考勤记录
    @Insert("INSERT INTO t_attendance_info(" +
            "attendance_id, archive_id, attendance_date, attendance_status, " +
            "late_minutes, leave_days, absent_days, create_time) " +
            "VALUES(" +
            "#{attendanceId}, #{archiveId}, #{attendanceDate}, #{attendanceStatus}, " +
            "#{lateMinutes}, #{leaveDays}, #{absentDays}, #{createTime})")
    int insert(AttendanceInfo attendance);
    
    // 批量插入
    @Insert("<script>" +
            "INSERT INTO t_attendance_info(" +
            "attendance_id, archive_id, attendance_date, attendance_status, " +
            "late_minutes, leave_days, absent_days, create_time) VALUES " +
            "<foreach collection='list' item='item' separator=','>" +
            "(#{item.attendanceId}, #{item.archiveId}, #{item.attendanceDate}, #{item.attendanceStatus}, " +
            "#{item.lateMinutes}, #{item.leaveDays}, #{item.absentDays}, #{item.createTime})" +
            "</foreach>" +
            "</script>")
    int batchInsert(@Param("list") List<AttendanceInfo> list);
    
    // 更新考勤记录
    @Update("UPDATE t_attendance_info SET " +
            "attendance_status = #{attendanceStatus}, " +
            "late_minutes = #{lateMinutes}, " +
            "leave_days = #{leaveDays}, " +
            "absent_days = #{absentDays}, " +
            "update_time = #{updateTime} " +
            "WHERE attendance_id = #{attendanceId}")
    int update(AttendanceInfo attendance);
    
    // 根据ID查询
    @Select("SELECT a.*, e.emp_name " +
            "FROM t_attendance_info a " +
            "LEFT JOIN t_employee_archive e ON a.archive_id = e.archive_id " +
            "WHERE a.attendance_id = #{attendanceId}")
    AttendanceInfo selectById(@Param("attendanceId") String attendanceId);
    
    // 查询员工考勤
    @Select("<script>" +
            "SELECT a.*, e.emp_name " +
            "FROM t_attendance_info a " +
            "LEFT JOIN t_employee_archive e ON a.archive_id = e.archive_id " +
            "WHERE a.archive_id = #{archiveId} " +
            "<if test='startDate != null and startDate != \"\"'> AND a.attendance_date &gt;= #{startDate} </if>" +
            "<if test='endDate != null and endDate != \"\"'> AND a.attendance_date &lt;= #{endDate} </if>" +
            "ORDER BY a.attendance_date DESC" +
            "</script>")
    List<AttendanceInfo> selectByArchiveId(Map<String, Object> params);
    
    // 查询部门考勤
    @Select("SELECT a.*, e.emp_name " +
            "FROM t_attendance_info a " +
            "LEFT JOIN t_employee_archive e ON a.archive_id = e.archive_id " +
            "WHERE e.org_id = #{orgId} AND a.attendance_date = #{date} " +
            "ORDER BY e.emp_name")
    List<AttendanceInfo> selectByOrgIdAndDate(@Param("orgId") String orgId, @Param("date") String date);
    
    // 查询异常考勤
    @Select("<script>" +
            "SELECT a.*, e.emp_name " +
            "FROM t_attendance_info a " +
            "LEFT JOIN t_employee_archive e ON a.archive_id = e.archive_id " +
            "WHERE a.attendance_status != 1 " +
            "<if test='startDate != null and startDate != \"\"'> AND a.attendance_date &gt;= #{startDate} </if>" +
            "<if test='endDate != null and endDate != \"\"'> AND a.attendance_date &lt;= #{endDate} </if>" +
            "ORDER BY a.attendance_date DESC" +
            "</script>")
    List<AttendanceInfo> selectAbnormal(Map<String, Object> params);
    
    // 统计月度考勤
    @Select("SELECT " +
            "COUNT(*) as total, " +
            "SUM(CASE WHEN attendance_status = 1 THEN 1 ELSE 0 END) as normal, " +
            "SUM(CASE WHEN attendance_status = 2 THEN 1 ELSE 0 END) as late, " +
            "SUM(CASE WHEN attendance_status = 3 THEN 1 ELSE 0 END) as early, " +
            "SUM(CASE WHEN attendance_status = 4 THEN 1 ELSE 0 END) as absent, " +
            "SUM(CASE WHEN attendance_status = 5 THEN 1 ELSE 0 END) as leave " +
            "FROM t_attendance_info " +
            "WHERE DATE_FORMAT(attendance_date, '%Y-%m') = #{month}")
    Map<String, Object> selectMonthlyStatistics(@Param("month") String month);
    
    // 统计员工月度考勤
    @Select("SELECT " +
            "COUNT(*) as total, " +
            "SUM(CASE WHEN attendance_status = 2 THEN 1 ELSE 0 END) as late_count, " +
            "SUM(CASE WHEN attendance_status = 4 THEN absent_days ELSE 0 END) as absent_days " +
            "FROM t_attendance_info " +
            "WHERE archive_id = #{archiveId} " +
            "AND DATE_FORMAT(attendance_date, '%Y-%m') = #{month}")
    Map<String, Object> selectEmployeeMonthlyStats(@Param("archiveId") String archiveId, @Param("month") String month);
    
    // 删除考勤记录
    @Delete("DELETE FROM t_attendance_info WHERE attendance_id = #{attendanceId}")
    int delete(@Param("attendanceId") String attendanceId);
    
    // 检查是否存在记录
    @Select("SELECT COUNT(*) FROM t_attendance_info " +
            "WHERE archive_id = #{archiveId} AND attendance_date = #{date}")
    int exists(@Param("archiveId") String archiveId, @Param("date") String date);
}