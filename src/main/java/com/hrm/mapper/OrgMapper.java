package com.hrm.mapper;

import com.hrm.entity.OrgInfo;
import org.apache.ibatis.annotations.*;
import java.util.List;
import java.util.Map;
import java.util.Map;

@Mapper
public interface OrgMapper {
    
    // 插入机构
    @Insert("INSERT INTO t_org_info(org_id, org_name, org_level, parent_org_id, create_time) " +
            "VALUES(#{orgId}, #{orgName}, #{orgLevel}, #{parentOrgId}, #{createTime})")
    int insert(OrgInfo orgInfo);
    
    // 更新机构
    @Update("UPDATE t_org_info SET org_name = #{orgName}, parent_org_id = #{parentOrgId}, " +
            "update_time = #{updateTime} WHERE org_id = #{orgId}")
    int update(OrgInfo orgInfo);
    
    // 删除机构
    @Delete("DELETE FROM t_org_info WHERE org_id = #{orgId}")
    int delete(@Param("orgId") String orgId);
    
    // 根据ID查询
    @Select("SELECT o1.*, o2.org_name as parent_org_name " +
            "FROM t_org_info o1 " +
            "LEFT JOIN t_org_info o2 ON o1.parent_org_id = o2.org_id " +
            "WHERE o1.org_id = #{orgId}")
    OrgInfo selectById(@Param("orgId") String orgId);
    
    // 查询所有机构
    @Select("SELECT o1.*, o2.org_name as parent_org_name " +
            "FROM t_org_info o1 " +
            "LEFT JOIN t_org_info o2 ON o1.parent_org_id = o2.org_id " +
            "ORDER BY o1.org_level, o1.org_id")
    List<OrgInfo> selectAll();
    
    // 根据层级查询
    @Select("SELECT * FROM t_org_info WHERE org_level = #{level} ORDER BY org_id")
    List<OrgInfo> selectByLevel(@Param("level") Integer level);
    
    // 根据父机构查询子机构
    @Select("SELECT * FROM t_org_info WHERE parent_org_id = #{parentOrgId} ORDER BY org_id")
    List<OrgInfo> selectByParentId(@Param("parentOrgId") String parentOrgId);
    
    // 搜索机构
    @Select("SELECT o1.*, o2.org_name as parent_org_name " +
            "FROM t_org_info o1 " +
            "LEFT JOIN t_org_info o2 ON o1.parent_org_id = o2.org_id " +
            "WHERE o1.org_name LIKE CONCAT('%', #{keyword}, '%') " +
            "ORDER BY o1.org_level, o1.org_id")
    List<OrgInfo> search(@Param("keyword") String keyword);
    
    // 检查是否有子机构
    @Select("SELECT COUNT(*) FROM t_org_info WHERE parent_org_id = #{orgId}")
    int hasChildren(@Param("orgId") String orgId);
    
    // 检查机构下是否有员工
    @Select("SELECT COUNT(*) FROM t_employee_archive WHERE org_id = #{orgId} AND archive_status = 2")
    int hasEmployees(@Param("orgId") String orgId);
    
    // 获取机构树
    @Select("WITH RECURSIVE org_tree AS (" +
            "  SELECT org_id, org_name, org_level, parent_org_id, create_time " +
            "  FROM t_org_info WHERE parent_org_id IS NULL " +
            "  UNION ALL " +
            "  SELECT o.org_id, o.org_name, o.org_level, o.parent_org_id, o.create_time " +
            "  FROM t_org_info o " +
            "  INNER JOIN org_tree ot ON o.parent_org_id = ot.org_id" +
            ") SELECT * FROM org_tree ORDER BY org_level, org_id")
    List<OrgInfo> selectOrgTree();
    
    // 获取机构统计
    @Select("SELECT " +
            "COUNT(*) as total, " +
            "SUM(CASE WHEN org_level = 1 THEN 1 ELSE 0 END) as level1, " +
            "SUM(CASE WHEN org_level = 2 THEN 1 ELSE 0 END) as level2, " +
            "SUM(CASE WHEN org_level = 3 THEN 1 ELSE 0 END) as level3 " +
            "FROM t_org_info")
    List<Map<String, Object>> selectOrgStatistics();
}