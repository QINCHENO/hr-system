package com.hrm.util;

/**
 * 系统常量类
 */
public class Constants {
    
    // 系统配置
    public static final String SYSTEM_NAME = "人力资源管理系统";
    public static final String SYSTEM_VERSION = "1.0.0";
    public static final String SYSTEM_COPYRIGHT = "© 2025 HRM System";
    
    // 性别常量
    public static final String GENDER_MALE = "男";
    public static final String GENDER_FEMALE = "女";
    public static final int GENDER_MALE_CODE = 1;
    public static final int GENDER_FEMALE_CODE = 2;
    
    // 职称常量
    public static final int TITLE_PRIMARY = 1;    // 初级
    public static final int TITLE_INTERMEDIATE = 2; // 中级
    public static final int TITLE_SENIOR = 3;     // 高级
    
    // 档案状态
    public static final int ARCHIVE_STATUS_PENDING = 1;    // 待复核
    public static final int ARCHIVE_STATUS_NORMAL = 2;     // 正常
    public static final int ARCHIVE_STATUS_DELETED = 3;    // 已删除
    
    // 调动标记
    public static final int TRANSFER_FLAG_NONE = 0;        // 无调动
    public static final int TRANSFER_FLAG_PENDING = 1;     // 待审批
    public static final int TRANSFER_FLAG_COMPLETED = 2;   // 已完成
    
    // 薪酬标准状态
    public static final int SALARY_STD_PENDING = 1;        // 待复核
    public static final int SALARY_STD_APPROVED = 2;       // 已通过
    public static final int SALARY_STD_REJECTED = 3;       // 已驳回
    
    // 薪酬发放状态
    public static final int PAY_STATUS_PENDING = 1;        // 待复核
    public static final int PAY_STATUS_PROCESSING = 2;     // 执行中
    public static final int PAY_STATUS_COMPLETED = 3;      // 已完成
    
    // 考勤状态
    public static final int ATTENDANCE_NORMAL = 1;         // 正常
    public static final int ATTENDANCE_LATE = 2;           // 迟到
    public static final int ATTENDANCE_EARLY = 3;          // 早退
    public static final int ATTENDANCE_ABSENT = 4;         // 旷工
    public static final int ATTENDANCE_LEAVE = 5;          // 请假
    
    // 奖惩类型
    public static final int RP_TYPE_REWARD = 1;            // 奖励
    public static final int RP_TYPE_PUNISH = 2;            // 惩罚
    
    // 奖惩状态
    public static final int RP_STATUS_PENDING = 1;         // 待审批
    public static final int RP_STATUS_EFFECTIVE = 2;       // 已生效
    public static final int RP_STATUS_CANCELLED = 3;       // 已作废
    
    // 用户状态
    public static final int USER_STATUS_ACTIVE = 1;        // 正常
    public static final int USER_STATUS_INACTIVE = 0;      // 禁用
    
    // 角色ID
    public static final String ROLE_BOSS = "ROLE_BOSS";    // 老板
    public static final String ROLE_HR = "ROLE_HR";        // 人事部
    public static final String ROLE_FINANCE = "ROLE_FINANCE"; // 财务部
    public static final String ROLE_EMPLOYEE = "ROLE_EMPLOYEE"; // 员工
    
    // 机构层级
    public static final int ORG_LEVEL_1 = 1;               // 一级机构
    public static final int ORG_LEVEL_2 = 2;               // 二级机构
    public static final int ORG_LEVEL_3 = 3;               // 三级机构
    
    // 薪资项目类型
    public static final int SALARY_ITEM_INCOME = 1;        // 收入项
    public static final int SALARY_ITEM_DEDUCT = 2;        // 扣除项
    
    // 薪资变更类型
    public static final int SALARY_CHANGE_STANDARD = 1;    // 薪酬标准变更
    public static final int SALARY_CHANGE_PAY = 2;         // 薪酬发放变更
    
    // 分页常量
    public static final int DEFAULT_PAGE_SIZE = 20;
    public static final int MAX_PAGE_SIZE = 100;
    
    // 日期格式
    public static final String DATE_FORMAT = "yyyy-MM-dd";
    public static final String DATETIME_FORMAT = "yyyy-MM-dd HH:mm:ss";
    public static final String MONTH_FORMAT = "yyyy-MM";
    
    // 文件上传限制
    public static final long MAX_FILE_SIZE = 10 * 1024 * 1024; // 10MB
    public static final String[] ALLOWED_IMAGE_TYPES = {
        "image/jpeg", "image/png", "image/gif", "image/bmp"
    };
    
    // 默认值
    public static final Double DEFAULT_SALARY = 0.0;
    public static final Integer DEFAULT_AGE = 0;
    
    // 业务规则
    public static final int WORK_DAYS_PER_MONTH = 22;      // 每月工作日数
    public static final int WORK_HOURS_PER_DAY = 8;        // 每日工作小时数
    
    // 社保公积金比例
    public static final double PENSION_INSURANCE_RATE = 0.08;   // 养老保险 8%
    public static final double MEDICAL_INSURANCE_RATE = 0.02;   // 医疗保险 2%
    public static final double MEDICAL_INSURANCE_FIXED = 3.0;   // 医疗保险固定3元
    public static final double UNEMPLOYMENT_INSURANCE_RATE = 0.005; // 失业保险 0.5%
    public static final double HOUSING_FUND_RATE = 0.08;        // 住房公积金 8%
}