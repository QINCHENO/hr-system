package com.hrm.config;

import com.hrm.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import jakarta.servlet.http.HttpServletResponse;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Autowired
    private UserService userService;

    @Autowired
    private JwtAuthenticationFilter jwtAuthenticationFilter;

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf().disable()  // 禁用CSRF（前后端分离项目）
                .cors().and()      // 启用CORS

                // 异常处理
                .exceptionHandling()
                .authenticationEntryPoint((request, response, authException) -> {
                    response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "未认证");
                })
                .accessDeniedHandler((request, response, accessDeniedException) -> {
                    response.sendError(HttpServletResponse.SC_FORBIDDEN, "权限不足");
                })
                .and()

                // 授权配置
                .authorizeHttpRequests(authz -> authz
                        // 公开接口（无需认证）
                        .requestMatchers(
                                "/api/auth/login",
                                "/api/auth/logout",
                                "/static/**",
                                "/favicon.ico",
                                "/error"
                        ).permitAll()

                        // 老板权限（所有接口）
                        .requestMatchers(
                                "/api/admin/**",
                                "/api/boss/**"
                        ).hasRole("BOSS")

                        // 人事部权限
                        .requestMatchers(
                                "/api/archive/**",
                                "/api/org/**",
                                "/api/post/**",
                                "/api/employee/**"
                        ).hasAnyRole("BOSS", "HR")

                        // 财务部权限
                        .requestMatchers(
                                "/api/salary/**",
                                "/api/pay/**",
                                "/api/reward/**",
                                "/api/attendance/**"
                        ).hasAnyRole("BOSS", "FINANCE")

                        // 员工权限（只能访问自己的信息）
                        .requestMatchers(
                                "/api/my/**",
                                "/api/self/**"
                        ).hasAnyRole("BOSS", "HR", "FINANCE", "EMPLOYEE")

                        // 其他所有请求都需要认证
                        .anyRequest().authenticated()
                )

                // 添加JWT过滤器
                .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class)

                // 禁用session（使用JWT无状态）
                .sessionManagement(session -> session.disable());

        return http.build();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authConfig) throws Exception {
        return authConfig.getAuthenticationManager();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}