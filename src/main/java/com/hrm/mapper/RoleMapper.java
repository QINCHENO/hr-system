package com.hrm.mapper;

import com.hrm.entity.Role;
import org.apache.ibatis.annotations.*;
import java.util.List;

@Mapper
public interface RoleMapper {
    
    // 插入角色
    @Insert("INSERT INTO t_role(role_id, role_name, role_desc, permissions, create_time) " +
            "VALUES(#{roleId}, #{roleName}, #{roleDesc}, #{permissions}, #{createTime})")
    int insert(Role role);
    
    // 更新角色
    @Update("UPDATE t_role SET " +
            "role_name = #{roleName}, role_desc = #{roleDesc}, permissions = #{permissions} " +
            "WHERE role_id = #{roleId}")
    int update(Role role);
    
    // 删除角色
    @Delete("DELETE FROM t_role WHERE role_id = #{roleId}")
    int delete(@Param("roleId") String roleId);
    
    // 根据ID查询
    @Select("SELECT * FROM t_role WHERE role_id = #{roleId}")
    Role selectById(@Param("roleId") String roleId);
    
    // 查询所有角色
    @Select("SELECT * FROM t_role ORDER BY create_time")
    List<Role> selectAll();
    
    // 根据角色名查询
    @Select("SELECT * FROM t_role WHERE role_name = #{roleName}")
    Role selectByRoleName(@Param("roleName") String roleName);
    
    // 检查角色是否被使用
    @Select("SELECT COUNT(*) FROM t_user WHERE role_id = #{roleId}")
    int isRoleUsed(@Param("roleId") String roleId);
}