package com.hrm.mapper;

import com.hrm.entity.SalaryItem;
import org.apache.ibatis.annotations.*;
import java.util.List;

@Mapper
public interface SalaryItemMapper {
    
    // 插入薪酬项目
    @Insert("INSERT INTO t_salary_item(item_id, item_name, item_type, calculate_rule, create_time) " +
            "VALUES(#{itemId}, #{itemName}, #{itemType}, #{calculateRule}, #{createTime})")
    int insert(SalaryItem item);
    
    // 更新薪酬项目
    @Update("UPDATE t_salary_item SET " +
            "item_name = #{itemName}, item_type = #{itemType}, calculate_rule = #{calculateRule}, " +
            "update_time = #{updateTime} " +
            "WHERE item_id = #{itemId}")
    int update(SalaryItem item);
    
    // 删除薪酬项目
    @Delete("DELETE FROM t_salary_item WHERE item_id = #{itemId}")
    int delete(@Param("itemId") String itemId);
    
    // 根据ID查询
    @Select("SELECT * FROM t_salary_item WHERE item_id = #{itemId}")
    SalaryItem selectById(@Param("itemId") String itemId);
    
    // 查询所有薪酬项目
    @Select("SELECT * FROM t_salary_item ORDER BY item_type, create_time")
    List<SalaryItem> selectAll();
    
    // 根据类型查询
    @Select("SELECT * FROM t_salary_item WHERE item_type = #{itemType} ORDER BY create_time")
    List<SalaryItem> selectByType(@Param("itemType") Integer itemType);
    
    // 搜索薪酬项目
    @Select("SELECT * FROM t_salary_item " +
            "WHERE item_name LIKE CONCAT('%', #{keyword}, '%') " +
            "ORDER BY item_type, create_time")
    List<SalaryItem> search(@Param("keyword") String keyword);
    
    // 检查项目是否被使用
    @Select("SELECT COUNT(*) FROM t_salary_std_item WHERE item_id = #{itemId}")
    int isItemUsed(@Param("itemId") String itemId);
}