package com.hrm.mapper;

import com.hrm.entity.User;
import org.apache.ibatis.annotations.*;
import java.util.List;
import java.util.Map;
import java.util.Map;

@Mapper
public interface UserMapper {
    
    // 插入用户
    @Insert("INSERT INTO t_user(user_id, username, password, real_name, role_id, org_id, status, create_time) " +
            "VALUES(#{userId}, #{username}, #{password}, #{realName}, #{roleId}, #{orgId}, #{status}, #{createTime})")
    int insert(User user);
    
    // 更新用户
    @Update("<script>" +
            "UPDATE t_user SET " +
            "<if test='realName != null'>real_name = #{realName},</if>" +
            "<if test='password != null'>password = #{password},</if>" +
            "<if test='roleId != null'>role_id = #{roleId},</if>" +
            "<if test='orgId != null'>org_id = #{orgId},</if>" +
            "<if test='status != null'>status = #{status},</if>" +
            "user_id = #{userId} " +
            "WHERE user_id = #{userId}" +
            "</script>")
    int update(User user);
    
    // 删除用户
    @Delete("DELETE FROM t_user WHERE user_id = #{userId}")
    int delete(@Param("userId") String userId);
    
    // 根据ID查询
    @Select("SELECT u.*, r.role_name, o.org_name " +
            "FROM t_user u " +
            "LEFT JOIN t_role r ON u.role_id = r.role_id " +
            "LEFT JOIN t_org_info o ON u.org_id = o.org_id " +
            "WHERE u.user_id = #{userId}")
    User selectById(@Param("userId") String userId);
    
    // 根据用户名查询
    @Select("SELECT u.*, r.role_name, r.permissions " +
            "FROM t_user u " +
            "LEFT JOIN t_role r ON u.role_id = r.role_id " +
            "WHERE u.username = #{username}")
    User selectByUsername(@Param("username") String username);
    
    // 查询所有用户
    @Select("SELECT u.*, r.role_name, o.org_name " +
            "FROM t_user u " +
            "LEFT JOIN t_role r ON u.role_id = r.role_id " +
            "LEFT JOIN t_org_info o ON u.org_id = o.org_id " +
            "ORDER BY u.create_time DESC")
    List<User> selectAll();
    
    // 根据角色查询用户
    @Select("SELECT u.*, r.role_name, o.org_name " +
            "FROM t_user u " +
            "LEFT JOIN t_role r ON u.role_id = r.role_id " +
            "LEFT JOIN t_org_info o ON u.org_id = o.org_id " +
            "WHERE u.role_id = #{roleId} " +
            "ORDER BY u.real_name")
    List<User> selectByRoleId(@Param("roleId") String roleId);
    
    // 根据机构查询用户
    @Select("SELECT u.*, r.role_name, o.org_name " +
            "FROM t_user u " +
            "LEFT JOIN t_role r ON u.role_id = r.role_id " +
            "LEFT JOIN t_org_info o ON u.org_id = o.org_id " +
            "WHERE u.org_id = #{orgId} " +
            "ORDER BY u.real_name")
    List<User> selectByOrgId(@Param("orgId") String orgId);
    
    // 搜索用户
    @Select("SELECT u.*, r.role_name, o.org_name " +
            "FROM t_user u " +
            "LEFT JOIN t_role r ON u.role_id = r.role_id " +
            "LEFT JOIN t_org_info o ON u.org_id = o.org_id " +
            "WHERE u.username LIKE CONCAT('%', #{keyword}, '%') " +
            "OR u.real_name LIKE CONCAT('%', #{keyword}, '%') " +
            "ORDER BY u.create_time DESC")
    List<User> search(@Param("keyword") String keyword);
    
    // 检查用户名是否存在
    @Select("SELECT COUNT(*) FROM t_user WHERE username = #{username}")
    int countByUsername(@Param("username") String username);
    
    // 获取用户统计
    @Select("SELECT " +
            "COUNT(*) as total, " +
            "SUM(CASE WHEN status = 1 THEN 1 ELSE 0 END) as active, " +
            "SUM(CASE WHEN status = 0 THEN 1 ELSE 0 END) as inactive " +
            "FROM t_user")
    List<Map<String, Object>> selectUserStatistics();
    
    // 根据角色统计用户
    @Select("SELECT r.role_name, COUNT(u.user_id) as user_count " +
            "FROM t_role r " +
            "LEFT JOIN t_user u ON r.role_id = u.role_id " +
            "GROUP BY r.role_id, r.role_name")
    List<Map<String, Object>> selectUserCountByRole();
}