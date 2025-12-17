package com.hrm.util;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

/**
 * JWT Token工具类
 */
@Component
public class JwtTokenUtil {
    
    @Value("${jwt.secret:hrm-system-secret-key}")
    private String secret;
    
    @Value("${jwt.expiration:86400}")
    private Long expiration; // 过期时间，单位：秒
    
    @Value("${jwt.header:Authorization}")
    private String header;
    
    @Value("${jwt.token-prefix:Bearer}")
    private String tokenPrefix;
    
    // 从配置文件中获取密钥
    private SecretKey getSecretKey() {
        return Keys.hmacShaKeyFor(secret.getBytes());
    }
    
    // 从token中获取用户名
    public String getUsernameFromToken(String token) {
        return getClaimFromToken(token, Claims::getSubject);
    }
    
    // 从token中获取过期时间
    public Date getExpirationDateFromToken(String token) {
        return getClaimFromToken(token, Claims::getExpiration);
    }
    
    // 从token中获取指定信息
    public <T> T getClaimFromToken(String token, Function<Claims, T> claimsResolver) {
        final Claims claims = getAllClaimsFromToken(token);
        return claimsResolver.apply(claims);
    }
    
    // 从token中获取所有信息
    private Claims getAllClaimsFromToken(String token) {
        return Jwts.parser()
                .setSigningKey(getSecretKey())
                .parseClaimsJws(token)
                .getBody();
    }
    
    // 检查token是否过期
    private Boolean isTokenExpired(String token) {
        final Date expiration = getExpirationDateFromToken(token);
        return expiration.before(new Date());
    }
    
    // 生成token（使用用户名）
    public String generateToken(String username) {
        Map<String, Object> claims = new HashMap<>();
        return doGenerateToken(claims, username);
    }
    
    // 生成token（使用UserDetails）
    public String generateToken(UserDetails userDetails) {
        Map<String, Object> claims = new HashMap<>();
        claims.put("roles", userDetails.getAuthorities());
        return doGenerateToken(claims, userDetails.getUsername());
    }
    
    // 生成token的核心方法
    private String doGenerateToken(Map<String, Object> claims, String subject) {
        final Date createdDate = new Date();
        final Date expirationDate = new Date(createdDate.getTime() + expiration * 1000);
        
        return Jwts.builder()
                .setClaims(claims)
                .setSubject(subject)
                .setIssuedAt(createdDate)
                .setExpiration(expirationDate)
                .signWith(getSecretKey(), SignatureAlgorithm.HS512)
                .compact();
    }
    
    // 验证token
    public Boolean validateToken(String token, UserDetails userDetails) {
        final String username = getUsernameFromToken(token);
        return (username.equals(userDetails.getUsername()) && !isTokenExpired(token));
    }
    
    // 验证token是否有效
    public Boolean validateToken(String token) {
        try {
            Jwts.parser().setSigningKey(getSecretKey()).parseClaimsJws(token);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    
    // 刷新token
    public String refreshToken(String token) {
        final Claims claims = getAllClaimsFromToken(token);
        claims.setIssuedAt(new Date());
        return doGenerateToken(claims, claims.getSubject());
    }
    
    // 获取token剩余时间（毫秒）
    public long getRemainingMilliseconds(String token) {
        final Date expiration = getExpirationDateFromToken(token);
        final Date now = new Date();
        return expiration.getTime() - now.getTime();
    }
    
    // 获取请求头名称
    public String getHeader() {
        return header;
    }
    
    // 获取token前缀
    public String getTokenPrefix() {
        return tokenPrefix;
    }
    
    // 获取完整的token头
    public String getFullTokenHeader() {
        return tokenPrefix + " " + header;
    }
    
    // 从完整token字符串中提取token
    public String extractToken(String fullToken) {
        if (fullToken != null && fullToken.startsWith(tokenPrefix)) {
            return fullToken.substring(tokenPrefix.length()).trim();
        }
        return fullToken;
    }
}