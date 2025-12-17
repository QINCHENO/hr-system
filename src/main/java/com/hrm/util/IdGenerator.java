package com.hrm.util;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.UUID;

/**
 * ID生成工具类
 */
public class IdGenerator {
    
    private static final SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("yyyyMMdd");
    private static final SimpleDateFormat DATETIME_FORMAT = new SimpleDateFormat("yyyyMMddHHmmss");
    private static int sequence = 0;
    private static final int MAX_SEQUENCE = 9999;
    
    /**
     * 生成档案ID
     * 格式：ARCH + 年月日 + 4位随机数
     */
    public static String generateArchiveId(String orgCode) {
        String datePart = DATE_FORMAT.format(new Date());
        String randomPart = String.format("%04d", (int)(Math.random() * 10000));
        return "ARCH" + datePart + randomPart;
    }
    
    /**
     * 生成薪酬标准ID
     * 格式：SAL + 年月日 + 3位序号
     */
    public static String generateSalaryStdId() {
        String datePart = DATE_FORMAT.format(new Date());
        synchronized (IdGenerator.class) {
            sequence = (sequence + 1) % (MAX_SEQUENCE + 1);
        }
        String seqPart = String.format("%03d", sequence);
        return "SAL" + datePart + seqPart;
    }
    
    /**
     * 生成薪酬单ID
     * 格式：PAY + 年月日 + 3位序号
     */
    public static String generatePayOrderId() {
        String datePart = DATE_FORMAT.format(new Date());
        synchronized (IdGenerator.class) {
            sequence = (sequence + 1) % (MAX_SEQUENCE + 1);
        }
        String seqPart = String.format("%03d", sequence);
        return "PAY" + datePart + seqPart;
    }
    
    /**
     * 生成考勤记录ID
     * 格式：ATT + 年月日时分秒 + 3位随机数
     */
    public static String generateAttendanceId() {
        String datetimePart = DATETIME_FORMAT.format(new Date());
        String randomPart = String.format("%03d", (int)(Math.random() * 1000));
        return "ATT" + datetimePart + randomPart;
    }
    
    /**
     * 生成奖惩记录ID
     * 格式：RP + 年月日 + 3位序号
     */
    public static String generateRewardPunishId() {
        String datePart = DATE_FORMAT.format(new Date());
        synchronized (IdGenerator.class) {
            sequence = (sequence + 1) % (MAX_SEQUENCE + 1);
        }
        String seqPart = String.format("%03d", sequence);
        return "RP" + datePart + seqPart;
    }
    
    /**
     * 生成用户ID
     * 格式：U + 年月日 + 4位随机数
     */
    public static String generateUserId() {
        String datePart = DATE_FORMAT.format(new Date());
        String randomPart = String.format("%04d", (int)(Math.random() * 10000));
        return "U" + datePart + randomPart;
    }
    
    /**
     * 生成机构ID
     * 一级机构：01, 02, 03...
     * 二级机构：0101, 0102...
     * 三级机构：010101, 010102...
     */
    public static String generateOrgId(Integer level, String parentOrgId, Integer currentCount) {
        if (level == 1) {
            // 一级机构：2位数字
            return String.format("%02d", currentCount + 1);
        } else if (level == 2) {
            // 二级机构：父机构编号 + 2位数字
            return parentOrgId + String.format("%02d", currentCount + 1);
        } else if (level == 3) {
            // 三级机构：父机构编号 + 2位数字
            return parentOrgId + String.format("%02d", currentCount + 1);
        }
        throw new IllegalArgumentException("无效的机构层级: " + level);
    }
    
    /**
     * 生成职位ID
     * 格式：机构编号 + 3位序号
     */
    public static String generatePostId(String orgId, Integer currentCount) {
        return orgId + String.format("%03d", currentCount + 1);
    }
    
    /**
     * 生成UUID
     */
    public static String generateUUID() {
        return UUID.randomUUID().toString().replace("-", "");
    }
    
    /**
     * 生成带前缀的ID
     */
    public static String generateId(String prefix) {
        return prefix + generateUUID().substring(0, 8);
    }
    
    /**
     * 生成时间戳ID
     */
    public static String generateTimestampId() {
        return String.valueOf(System.currentTimeMillis());
    }
    
    /**
     * 生成带时间戳的ID
     */
    public static String generateTimestampId(String prefix) {
        return prefix + System.currentTimeMillis();
    }
}