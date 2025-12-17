package com.hrm.util;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

/**
 * 日期时间工具类
 */
public class DateUtil {
    
    public static final String DATE_PATTERN = "yyyy-MM-dd";
    public static final String DATETIME_PATTERN = "yyyy-MM-dd HH:mm:ss";
    public static final String TIME_PATTERN = "HH:mm:ss";
    public static final String MONTH_PATTERN = "yyyy-MM";
    public static final String YEAR_PATTERN = "yyyy";
    
    private static final ThreadLocal<SimpleDateFormat> dateFormat = 
        ThreadLocal.withInitial(() -> new SimpleDateFormat(DATE_PATTERN));
    
    private static final ThreadLocal<SimpleDateFormat> datetimeFormat = 
        ThreadLocal.withInitial(() -> new SimpleDateFormat(DATETIME_PATTERN));
    
    private static final ThreadLocal<SimpleDateFormat> monthFormat = 
        ThreadLocal.withInitial(() -> new SimpleDateFormat(MONTH_PATTERN));
    
    /**
     * 格式化日期为字符串（yyyy-MM-dd）
     */
    public static String formatDate(Date date) {
        if (date == null) {
            return null;
        }
        return dateFormat.get().format(date);
    }
    
    /**
     * 格式化日期时间为字符串（yyyy-MM-dd HH:mm:ss）
     */
    public static String formatDateTime(Date date) {
        if (date == null) {
            return null;
        }
        return datetimeFormat.get().format(date);
    }
    
    /**
     * 格式化月份为字符串（yyyy-MM）
     */
    public static String formatMonth(Date date) {
        if (date == null) {
            return null;
        }
        return monthFormat.get().format(date);
    }
    
    /**
     * 解析字符串为日期（yyyy-MM-dd）
     */
    public static Date parseDate(String dateStr) {
        if (dateStr == null || dateStr.trim().isEmpty()) {
            return null;
        }
        try {
            return dateFormat.get().parse(dateStr);
        } catch (ParseException e) {
            throw new RuntimeException("日期格式错误: " + dateStr, e);
        }
    }
    
    /**
     * 解析字符串为日期时间（yyyy-MM-dd HH:mm:ss）
     */
    public static Date parseDateTime(String dateTimeStr) {
        if (dateTimeStr == null || dateTimeStr.trim().isEmpty()) {
            return null;
        }
        try {
            return datetimeFormat.get().parse(dateTimeStr);
        } catch (ParseException e) {
            throw new RuntimeException("日期时间格式错误: " + dateTimeStr, e);
        }
    }
    
    /**
     * 获取当前日期字符串（yyyy-MM-dd）
     */
    public static String getCurrentDate() {
        return formatDate(new Date());
    }
    
    /**
     * 获取当前日期时间字符串（yyyy-MM-dd HH:mm:ss）
     */
    public static String getCurrentDateTime() {
        return formatDateTime(new Date());
    }
    
    /**
     * 获取当前月份字符串（yyyy-MM）
     */
    public static String getCurrentMonth() {
        return formatMonth(new Date());
    }
    
    /**
     * 获取指定月份的第一天
     */
    public static Date getFirstDayOfMonth(String month) {
        try {
            Date date = monthFormat.get().parse(month);
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(date);
            calendar.set(Calendar.DAY_OF_MONTH, 1);
            return calendar.getTime();
        } catch (ParseException e) {
            throw new RuntimeException("月份格式错误: " + month, e);
        }
    }
    
    /**
     * 获取指定月份的最后一天
     */
    public static Date getLastDayOfMonth(String month) {
        try {
            Date date = monthFormat.get().parse(month);
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(date);
            calendar.set(Calendar.DAY_OF_MONTH, calendar.getActualMaximum(Calendar.DAY_OF_MONTH));
            return calendar.getTime();
        } catch (ParseException e) {
            throw new RuntimeException("月份格式错误: " + month, e);
        }
    }
    
    /**
     * 计算两个日期之间的天数差
     */
    public static int daysBetween(Date startDate, Date endDate) {
        Calendar start = Calendar.getInstance();
        start.setTime(startDate);
        start.set(Calendar.HOUR_OF_DAY, 0);
        start.set(Calendar.MINUTE, 0);
        start.set(Calendar.SECOND, 0);
        start.set(Calendar.MILLISECOND, 0);
        
        Calendar end = Calendar.getInstance();
        end.setTime(endDate);
        end.set(Calendar.HOUR_OF_DAY, 0);
        end.set(Calendar.MINUTE, 0);
        end.set(Calendar.SECOND, 0);
        end.set(Calendar.MILLISECOND, 0);
        
        long diff = end.getTimeInMillis() - start.getTimeInMillis();
        return (int) (diff / (1000 * 60 * 60 * 24));
    }
    
    /**
     * 添加天数
     */
    public static Date addDays(Date date, int days) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.add(Calendar.DAY_OF_MONTH, days);
        return calendar.getTime();
    }
    
    /**
     * 添加月份
     */
    public static Date addMonths(Date date, int months) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.add(Calendar.MONTH, months);
        return calendar.getTime();
    }
    
    /**
     * 获取年龄（根据出生日期）
     */
    public static int getAge(Date birthDate) {
        if (birthDate == null) {
            return 0;
        }
        
        Calendar birth = Calendar.getInstance();
        birth.setTime(birthDate);
        Calendar now = Calendar.getInstance();
        
        int age = now.get(Calendar.YEAR) - birth.get(Calendar.YEAR);
        
        // 如果当前月份小于出生月份，或者月份相同但日期小于出生日期，则年龄减1
        if (now.get(Calendar.MONTH) < birth.get(Calendar.MONTH) ||
            (now.get(Calendar.MONTH) == birth.get(Calendar.MONTH) && 
             now.get(Calendar.DAY_OF_MONTH) < birth.get(Calendar.DAY_OF_MONTH))) {
            age--;
        }
        
        return age;
    }
    
    /**
     * 判断日期是否在指定范围内
     */
    public static boolean isDateInRange(Date date, Date startDate, Date endDate) {
        if (date == null) {
            return false;
        }
        return !date.before(startDate) && !date.after(endDate);
    }
    
    /**
     * 获取星期几（1-7，1表示星期一）
     */
    public static int getDayOfWeek(Date date) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        int dayOfWeek = calendar.get(Calendar.DAY_OF_WEEK);
        // Calendar中星期日是1，星期一是2，调整为星期一是1
        return dayOfWeek == 1 ? 7 : dayOfWeek - 1;
    }
    
    /**
     * 判断是否为工作日（周一至周五）
     */
    public static boolean isWorkday(Date date) {
        int dayOfWeek = getDayOfWeek(date);
        return dayOfWeek >= 1 && dayOfWeek <= 5;
    }
}