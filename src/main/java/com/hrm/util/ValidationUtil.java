package com.hrm.util;

import java.util.regex.Pattern;

/**
 * 数据验证工具类
 */
public class ValidationUtil {
    
    // 正则表达式模式
    private static final Pattern EMAIL_PATTERN = 
        Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
    
    private static final Pattern PHONE_PATTERN = 
        Pattern.compile("^1[3-9]\\d{9}$");
    
    private static final Pattern ID_CARD_PATTERN = 
        Pattern.compile("^[1-9]\\d{5}(18|19|20)\\d{2}((0[1-9])|(1[0-2]))(([0-2][1-9])|10|20|30|31)\\d{3}[0-9Xx]$");
    
    private static final Pattern ZIP_CODE_PATTERN = 
        Pattern.compile("^[1-9]\\d{5}$");
    
    private static final Pattern USERNAME_PATTERN = 
        Pattern.compile("^[a-zA-Z][a-zA-Z0-9_]{3,19}$");
    
    /**
     * 验证邮箱格式
     */
    public static boolean isValidEmail(String email) {
        return email != null && EMAIL_PATTERN.matcher(email).matches();
    }
    
    /**
     * 验证手机号格式
     */
    public static boolean isValidPhone(String phone) {
        return phone != null && PHONE_PATTERN.matcher(phone).matches();
    }
    
    /**
     * 验证身份证号格式
     */
    public static boolean isValidIdCard(String idCard) {
        if (idCard == null || idCard.length() != 18) {
            return false;
        }
        
        // 基本格式验证
        if (!ID_CARD_PATTERN.matcher(idCard).matches()) {
            return false;
        }
        
        // 验证校验码
        return validateIdCardCheckCode(idCard);
    }
    
    /**
     * 验证邮政编码格式
     */
    public static boolean isValidZipCode(String zipCode) {
        return zipCode != null && ZIP_CODE_PATTERN.matcher(zipCode).matches();
    }
    
    /**
     * 验证用户名格式（4-20位字母开头，允许字母、数字、下划线）
     */
    public static boolean isValidUsername(String username) {
        return username != null && USERNAME_PATTERN.matcher(username).matches();
    }
    
    /**
     * 验证密码强度
     */
    public static boolean isValidPassword(String password) {
        if (password == null || password.length() < 8) {
            return false;
        }
        
        boolean hasUpper = false;
        boolean hasLower = false;
        boolean hasDigit = false;
        
        for (char c : password.toCharArray()) {
            if (Character.isUpperCase(c)) hasUpper = true;
            if (Character.isLowerCase(c)) hasLower = true;
            if (Character.isDigit(c)) hasDigit = true;
        }
        
        return hasUpper && hasLower && hasDigit;
    }
    
    /**
     * 验证年龄（0-150）
     */
    public static boolean isValidAge(Integer age) {
        return age != null && age >= 0 && age <= 150;
    }
    
    /**
     * 验证薪资（大于0）
     */
    public static boolean isValidSalary(Double salary) {
        return salary != null && salary >= 0;
    }
    
    /**
     * 验证百分比（0-100）
     */
    public static boolean isValidPercentage(Double percentage) {
        return percentage != null && percentage >= 0 && percentage <= 100;
    }
    
    /**
     * 验证日期字符串格式（yyyy-MM-dd）
     */
    public static boolean isValidDate(String dateStr) {
        try {
            DateUtil.parseDate(dateStr);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    
    /**
     * 验证是否为空或空白
     */
    public static boolean isBlank(String str) {
        return str == null || str.trim().isEmpty();
    }
    
    /**
     * 验证是否为非空
     */
    public static boolean isNotBlank(String str) {
        return !isBlank(str);
    }
    
    /**
     * 验证对象是否为null
     */
    public static boolean isNull(Object obj) {
        return obj == null;
    }
    
    /**
     * 验证对象是否为非null
     */
    public static boolean isNotNull(Object obj) {
        return !isNull(obj);
    }
    
    /**
     * 验证数字是否在范围内
     */
    public static boolean isInRange(Number value, Number min, Number max) {
        if (value == null) {
            return false;
        }
        double val = value.doubleValue();
        return val >= min.doubleValue() && val <= max.doubleValue();
    }
    
    /**
     * 验证字符串长度是否在范围内
     */
    public static boolean isLengthInRange(String str, int min, int max) {
        if (str == null) {
            return false;
        }
        int length = str.length();
        return length >= min && length <= max;
    }
    
    /**
     * 验证身份证校验码
     */
    private static boolean validateIdCardCheckCode(String idCard) {
        // 权重系数
        int[] weight = {7, 9, 10, 5, 8, 4, 2, 1, 6, 3, 7, 9, 10, 5, 8, 4, 2};
        // 校验码对应值
        char[] checkCode = {'1', '0', 'X', '9', '8', '7', '6', '5', '4', '3', '2'};
        
        int sum = 0;
        for (int i = 0; i < 17; i++) {
            sum += (idCard.charAt(i) - '0') * weight[i];
        }
        
        char calculatedCode = checkCode[sum % 11];
        char actualCode = idCard.charAt(17);
        
        return calculatedCode == actualCode || 
               (calculatedCode == 'X' && actualCode == 'x');
    }
}