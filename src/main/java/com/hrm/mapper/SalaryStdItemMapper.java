package com.hrm.mapper;

import com.hrm.entity.SalaryStdItem;
import org.apache.ibatis.annotations.*;
import java.util.List;

@Mapper
public interface SalaryStdItemMapper {
    
    // 插入明细项
    @Insert("INSERT INTO t_salary_std_item(std_item_id, salary_std_id, item_id, amount, calculate_rule) " +
            "VALUES(#{stdItemId}, #{salaryStdId}, #{itemId}, #{amount}, #{calculateRule})")
    int insert(SalaryStdItem item);
    
    // 批量插入
    @Insert("<script>" +
            "INSERT INTO t_salary_std_item(std_item_id, salary_std_id, item_id, amount, calculate_rule) VALUES " +
            "<foreach collection='items' item='item' separator=','>" +
            "(#{item.stdItemId}, #{item.salaryStdId}, #{item.itemId}, #{item.amount}, #{item.calculateRule})" +
            "</foreach>" +
            "</script>")
    int batchInsert(@Param("items") List<SalaryStdItem> items);
    
    // 更新明细项
    @Update("UPDATE t_salary_std_item SET " +
            "item_id = #{itemId}, amount = #{amount}, calculate_rule = #{calculateRule} " +
            "WHERE std_item_id = #{stdItemId}")
    int update(SalaryStdItem item);
    
    // 根据标准ID查询
    @Select("SELECT i.*, s.item_name, s.item_type " +
            "FROM t_salary_std_item i " +
            "LEFT JOIN t_salary_item s ON i.item_id = s.item_id " +
            "WHERE i.salary_std_id = #{stdId} " +
            "ORDER BY s.item_type, i.item_id")
    List<SalaryStdItem> selectByStdId(@Param("stdId") String stdId);
    
    // 根据ID查询
    @Select("SELECT i.*, s.item_name, s.item_type " +
            "FROM t_salary_std_item i " +
            "LEFT JOIN t_salary_item s ON i.item_id = s.item_id " +
            "WHERE i.std_item_id = #{itemId}")
    SalaryStdItem selectById(@Param("itemId") String itemId);
    
    // 删除明细项
    @Delete("DELETE FROM t_salary_std_item WHERE std_item_id = #{itemId}")
    int delete(@Param("itemId") String itemId);
    
    // 根据标准ID删除所有明细项
    @Delete("DELETE FROM t_salary_std_item WHERE salary_std_id = #{stdId}")
    int deleteByStdId(@Param("stdId") String stdId);
    
    // 检查明细项是否存在
    @Select("SELECT COUNT(*) FROM t_salary_std_item WHERE salary_std_id = #{stdId} AND item_id = #{itemId}")
    int exists(@Param("stdId") String stdId, @Param("itemId") String itemId);
}