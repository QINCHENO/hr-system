package com.hrm.mapper;

import com.hrm.entity.SalaryPayOrder;
import org.apache.ibatis.annotations.*;
import java.util.List;
import java.util.Map;

@Mapper
public interface SalaryPayOrderMapper {
    
    // 插入薪酬发放单
    @Insert("INSERT INTO t_salary_pay_order(" +
            "pay_order_id, org_id, total_person, total_base_salary, " +
            "registrant, regist_time, pay_status) " +
            "VALUES(" +
            "#{payOrderId}, #{orgId}, #{totalPerson}, #{totalBaseSalary}, " +
            "#{registrant}, #{registTime}, #{payStatus})")
    int insert(SalaryPayOrder order);
    
    // 更新薪酬发放单
    @Update("<script>" +
            "UPDATE t_salary_pay_order SET " +
            "<if test='payStatus != null'>pay_status = #{payStatus},</if>" +
            "<if test='reviewer != null'>reviewer = #{reviewer},</if>" +
            "<if test='reviewTime != null'>review_time = #{reviewTime},</if>" +
            "<if test='payDate != null'>pay_date = #{payDate},</if>" +
            "<if test='updateTime != null'>update_time = #{updateTime},</if>" +
            "pay_order_id = #{payOrderId} " +
            "WHERE pay_order_id = #{payOrderId}" +
            "</script>")
    int update(SalaryPayOrder order);
    
    // 根据ID查询
    @Select("SELECT o.*, org.org_name " +
            "FROM t_salary_pay_order o " +
            "LEFT JOIN t_org_info org ON o.org_id = org.org_id " +
            "WHERE o.pay_order_id = #{orderId}")
    SalaryPayOrder selectById(@Param("orderId") String orderId);
    
    // 根据状态查询
    @Select("SELECT o.*, org.org_name " +
            "FROM t_salary_pay_order o " +
            "LEFT JOIN t_org_info org ON o.org_id = org.org_id " +
            "WHERE o.pay_status = #{status} " +
            "ORDER BY o.regist_time DESC")
    List<SalaryPayOrder> selectByStatus(@Param("status") Integer status);
    
    // 条件查询
    @Select("<script>" +
            "SELECT o.*, org.org_name " +
            "FROM t_salary_pay_order o " +
            "LEFT JOIN t_org_info org ON o.org_id = org.org_id " +
            "WHERE 1=1 " +
            "<if test='orgId != null and orgId != \"\"'> AND o.org_id = #{orgId} </if>" +
            "<if test='payStatus != null'> AND o.pay_status = #{payStatus} </if>" +
            "<if test='startDate != null and startDate != \"\"'> AND DATE(o.regist_time) &gt;= #{startDate} </if>" +
            "<if test='endDate != null and endDate != \"\"'> AND DATE(o.regist_time) &lt;= #{endDate} </if>" +
            "<if test='keyword != null and keyword != \"\"'> " +
            "   AND (o.pay_order_id LIKE CONCAT('%', #{keyword}, '%') " +
            "        OR o.registrant LIKE CONCAT('%', #{keyword}, '%')) " +
            "</if>" +
            "ORDER BY o.regist_time DESC" +
            "</script>")
    List<SalaryPayOrder> selectByCondition(Map<String, Object> params);
    
    // 根据机构查询
    @Select("SELECT o.*, org.org_name " +
            "FROM t_salary_pay_order o " +
            "LEFT JOIN t_org_info org ON o.org_id = org.org_id " +
            "WHERE o.org_id = #{orgId} " +
            "ORDER BY o.regist_time DESC")
    List<SalaryPayOrder> selectByOrgId(@Param("orgId") String orgId);
    
    // 删除薪酬发放单
    @Delete("DELETE FROM t_salary_pay_order WHERE pay_order_id = #{orderId}")
    int delete(@Param("orderId") String orderId);
    
    // 获取薪酬发放统计
    @Select("SELECT " +
            "COUNT(*) as total, " +
            "SUM(total_base_salary) as total_salary, " +
            "SUM(total_person) as total_person, " +
            "SUM(CASE WHEN pay_status = 1 THEN 1 ELSE 0 END) as pending, " +
            "SUM(CASE WHEN pay_status = 2 THEN 1 ELSE 0 END) as processing, " +
            "SUM(CASE WHEN pay_status = 3 THEN 1 ELSE 0 END) as completed " +
            "FROM t_salary_pay_order")
    Map<String, Object> selectStatistics();
}