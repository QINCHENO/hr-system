package com.hrm.mapper;

import com.hrm.entity.SalaryPayDetail;
import org.apache.ibatis.annotations.*;
import java.util.List;
import java.util.Map;

@Mapper
public interface SalaryPayDetailMapper {
    
    // 插入发放明细
    @Insert("INSERT INTO t_salary_pay_detail(" +
            "pay_detail_id, pay_order_id, archive_id, base_salary, " +
            "performance_bonus, traffic_subsidy, meal_subsidy, " +
            "pension_insurance, medical_insurance, unemployment_insurance, " +
            "housing_fund, reward_amount, deduct_amount, attendance_deduct, " +
            "rp_amount, actual_pay) " +
            "VALUES(" +
            "#{payDetailId}, #{payOrderId}, #{archiveId}, #{baseSalary}, " +
            "#{performanceBonus}, #{trafficSubsidy}, #{mealSubsidy}, " +
            "#{pensionInsurance}, #{medicalInsurance}, #{unemploymentInsurance}, " +
            "#{housingFund}, #{rewardAmount}, #{deductAmount}, #{attendanceDeduct}, " +
            "#{rpAmount}, #{actualPay})")
    int insert(SalaryPayDetail detail);
    
    // 批量插入
    @Insert("<script>" +
            "INSERT INTO t_salary_pay_detail(" +
            "pay_detail_id, pay_order_id, archive_id, base_salary, " +
            "performance_bonus, traffic_subsidy, meal_subsidy, " +
            "pension_insurance, medical_insurance, unemployment_insurance, " +
            "housing_fund, reward_amount, deduct_amount, attendance_deduct, " +
            "rp_amount, actual_pay) VALUES " +
            "<foreach collection='details' item='detail' separator=','>" +
            "(#{detail.payDetailId}, #{detail.payOrderId}, #{detail.archiveId}, #{detail.baseSalary}, " +
            "#{detail.performanceBonus}, #{detail.trafficSubsidy}, #{detail.mealSubsidy}, " +
            "#{detail.pensionInsurance}, #{detail.medicalInsurance}, #{detail.unemploymentInsurance}, " +
            "#{detail.housingFund}, #{detail.rewardAmount}, #{detail.deductAmount}, #{detail.attendanceDeduct}, " +
            "#{detail.rpAmount}, #{detail.actualPay})" +
            "</foreach>" +
            "</script>")
    int batchInsert(@Param("details") List<SalaryPayDetail> details);
    
    // 更新发放明细
    @Update("<script>" +
            "UPDATE t_salary_pay_detail SET " +
            "<if test='performanceBonus != null'>performance_bonus = #{performanceBonus},</if>" +
            "<if test='rewardAmount != null'>reward_amount = #{rewardAmount},</if>" +
            "<if test='deductAmount != null'>deduct_amount = #{deductAmount},</if>" +
            "<if test='attendanceDeduct != null'>attendance_deduct = #{attendanceDeduct},</if>" +
            "<if test='rpAmount != null'>rp_amount = #{rpAmount},</if>" +
            "<if test='actualPay != null'>actual_pay = #{actualPay},</if>" +
            "<if test='updateTime != null'>update_time = #{updateTime},</if>" +
            "pay_detail_id = #{payDetailId} " +
            "WHERE pay_detail_id = #{payDetailId}" +
            "</script>")
    int update(SalaryPayDetail detail);
    
    // 根据发放单查询
    @Select("SELECT d.*, a.emp_name, a.id_card, o.org_name " +
            "FROM t_salary_pay_detail d " +
            "LEFT JOIN t_employee_archive a ON d.archive_id = a.archive_id " +
            "LEFT JOIN t_org_info o ON a.org_id = o.org_id " +
            "WHERE d.pay_order_id = #{orderId} " +
            "ORDER BY a.emp_name")
    List<SalaryPayDetail> selectByOrderId(@Param("orderId") String orderId);
    
    // 根据员工查询
    @Select("SELECT d.*, o.pay_order_id, o.regist_time, o.pay_date " +
            "FROM t_salary_pay_detail d " +
            "LEFT JOIN t_salary_pay_order o ON d.pay_order_id = o.pay_order_id " +
            "WHERE d.archive_id = #{archiveId} " +
            "AND o.pay_status = 3 " +  // 只查询已完成的
            "ORDER BY o.regist_time DESC")
    List<SalaryPayDetail> selectByArchiveId(@Param("archiveId") String archiveId);
    
    // 查询月度薪资
    @Select("<script>" +
            "SELECT d.*, o.pay_order_id, o.regist_time, o.pay_date " +
            "FROM t_salary_pay_detail d " +
            "LEFT JOIN t_salary_pay_order o ON d.pay_order_id = o.pay_order_id " +
            "WHERE d.archive_id = #{archiveId} " +
            "AND o.pay_status = 3 " +
            "<if test='startMonth != null and startMonth != \"\"'> " +
            "   AND DATE_FORMAT(o.pay_date, '%Y-%m') &gt;= #{startMonth} " +
            "</if>" +
            "<if test='endMonth != null and endMonth != \"\"'> " +
            "   AND DATE_FORMAT(o.pay_date, '%Y-%m') &lt;= #{endMonth} " +
            "</if>" +
            "ORDER BY o.regist_time DESC" +
            "</script>")
    List<SalaryPayDetail> selectByArchiveIdAndMonth(Map<String, Object> params);
    
    // 根据ID查询
    @Select("SELECT d.*, a.emp_name, o.org_name " +
            "FROM t_salary_pay_detail d " +
            "LEFT JOIN t_employee_archive a ON d.archive_id = a.archive_id " +
            "LEFT JOIN t_org_info o ON a.org_id = o.org_id " +
            "WHERE d.pay_detail_id = #{detailId}")
    SalaryPayDetail selectById(@Param("detailId") String detailId);
    
    // 删除发放明细
    @Delete("DELETE FROM t_salary_pay_detail WHERE pay_detail_id = #{detailId}")
    int delete(@Param("detailId") String detailId);
    
    // 根据发放单删除所有明细
    @Delete("DELETE FROM t_salary_pay_detail WHERE pay_order_id = #{orderId}")
    int deleteByOrderId(@Param("orderId") String orderId);
    
    // 检查是否已存在记录
    @Select("SELECT COUNT(*) FROM t_salary_pay_detail " +
            "WHERE pay_order_id = #{orderId} AND archive_id = #{archiveId}")
    int exists(@Param("orderId") String orderId, @Param("archiveId") String archiveId);
}