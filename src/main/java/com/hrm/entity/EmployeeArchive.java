package com.hrm.entity;  // 注意包名

import lombok.Data;
import java.util.Date;

@Data
public class EmployeeArchive {
    private String archiveId;          // 档案编号
    private String empName;           // 员工姓名
    private String gender;            // 性别
    private String idCard;            // 身份证号
    private String orgId;             // 机构ID
    private String postId;            // 职位ID
    private Integer title;            // 职称（1-初级，2-中级，3-高级）
    private Integer transferFlag;     // 调动标记（0-无调动，1-待审批，2-已完成）
    private String email;             // 邮箱
    private String phone;             // 电话
    private String mobile;            // 手机
    private String address;           // 住址
    private String zipCode;           // 邮编
    private String nationality;       // 国籍
    private String birthPlace;        // 出生地
    private Date birthDate;           // 出生日期
    private String nation;            // 民族
    private String religion;          // 宗教信仰
    private String politicalStatus;   // 政治面貌
    private Integer age;              // 年龄
    private String education;         // 学历
    private String hobby;             // 爱好
    private String resume;            // 个人履历
    private String familyRelation;    // 家庭关系
    private String remark;            // 备注
    private String registrant;        // 登记人
    private Date registTime;          // 登记时间
    private Integer archiveStatus;    // 档案状态（1-待复核，2-正常，3-已删除）
    private String reviewer;          // 复核人
    private Date reviewTime;          // 复核时间
    private Date updateTime;          // 更新时间
    private String photoUrl;          // 照片路径
    
    // 关联字段（不在数据库表中，用于查询显示）
    private String orgName;           // 机构名称
    private String postName;          // 职位名称
    private String titleName;         // 职称名称（中文）
    private String statusName;        // 状态名称（中文）
    
    // 获取职称中文名
    public String getTitleName() {
        if (title == null) return "";
        switch (title) {
            case 1: return "初级";
            case 2: return "中级";
            case 3: return "高级";
            default: return "未知";
        }
    }
    
    // 获取状态中文名
    public String getStatusName() {
        if (archiveStatus == null) return "";
        switch (archiveStatus) {
            case 1: return "待复核";
            case 2: return "正常";
            case 3: return "已删除";
            default: return "未知";
        }
    }
}