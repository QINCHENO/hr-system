package com.hrm.util;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.security.SecureRandom;
import java.util.Random;

/**
 * 密码工具类
 */
public class PasswordUtil {
    
    private static final PasswordEncoder PASSWORD_ENCODER = new BCryptPasswordEncoder();
    private static final Random RANDOM = new SecureRandom();
    
    // 密码强度等级
    public static final int WEAK = 1;      // 弱
    public static final int MEDIUM = 2;    // 中
    public static final int STRONG = 3;    // 强
    
    // 密码字符集
    private static final String UPPER = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final String LOWER = "abcdefghijklmnopqrstuvwxyz";
    private static final String DIGITS = "0123456789";
    private static final String SPECIAL = "!@#$%^&*()_+-=[]{}|;:,.<>?";
    
    /**
     * 加密密码
     */
    public static String encode(String rawPassword) {
        return PASSWORD_ENCODER.encode(rawPassword);
    }
    
    /**
     * 验证密码
     */
    public static boolean matches(String rawPassword, String encodedPassword) {
        return PASSWORD_ENCODER.matches(rawPassword, encodedPassword);
    }
    
    /**
     * 生成随机密码
     */
    public static String generateRandomPassword(int length, int strength) {
        StringBuilder password = new StringBuilder();
        String charSet = getCharSetByStrength(strength);
        
        // 确保包含各种字符
        password.append(getRandomChar(UPPER));
        password.append(getRandomChar(LOWER));
        password.append(getRandomChar(DIGITS));
        
        if (strength >= STRONG) {
            password.append(getRandomChar(SPECIAL));
        }
        
        // 填充剩余长度
        for (int i = password.length(); i < length; i++) {
            password.append(getRandomChar(charSet));
        }
        
        // 打乱顺序
        return shuffleString(password.toString());
    }
    
    /**
     * 检查密码强度
     */
    public static int checkPasswordStrength(String password) {
        if (password == null || password.length() < 6) {
            return WEAK;
        }
        
        boolean hasUpper = false;
        boolean hasLower = false;
        boolean hasDigit = false;
        boolean hasSpecial = false;
        
        for (char c : password.toCharArray()) {
            if (Character.isUpperCase(c)) hasUpper = true;
            if (Character.isLowerCase(c)) hasLower = true;
            if (Character.isDigit(c)) hasDigit = true;
            if (SPECIAL.indexOf(c) >= 0) hasSpecial = true;
        }
        
        int score = 0;
        if (hasUpper) score++;
        if (hasLower) score++;
        if (hasDigit) score++;
        if (hasSpecial) score++;
        
        if (password.length() >= 12 && score >= 4) {
            return STRONG;
        } else if (password.length() >= 8 && score >= 3) {
            return MEDIUM;
        } else {
            return WEAK;
        }
    }
    
    /**
     * 生成默认密码（123456的加密版本）
     */
    public static String getDefaultPassword() {
        return encode("123456");
    }
    
    /**
     * 验证密码是否符合策略
     */
    public static boolean validatePasswordPolicy(String password) {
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
     * 获取密码强度描述
     */
    public static String getStrengthDescription(int strength) {
        switch (strength) {
            case WEAK:
                return "弱（建议使用8位以上，包含大小写字母和数字）";
            case MEDIUM:
                return "中";
            case STRONG:
                return "强";
            default:
                return "未知";
        }
    }
    
    private static String getCharSetByStrength(int strength) {
        StringBuilder charSet = new StringBuilder();
        charSet.append(UPPER).append(LOWER).append(DIGITS);
        
        if (strength >= STRONG) {
            charSet.append(SPECIAL);
        }
        
        return charSet.toString();
    }
    
    private static char getRandomChar(String charSet) {
        return charSet.charAt(RANDOM.nextInt(charSet.length()));
    }
    
    private static String shuffleString(String input) {
        char[] characters = input.toCharArray();
        for (int i = characters.length - 1; i > 0; i--) {
            int index = RANDOM.nextInt(i + 1);
            char temp = characters[index];
            characters[index] = characters[i];
            characters[i] = temp;
        }
        return new String(characters);
    }
}