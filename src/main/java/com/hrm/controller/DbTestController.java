package com.hrm.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import javax.sql.DataSource;
import java.sql.Connection;

@RestController
public class DbTestController {

    @Autowired
    private DataSource dataSource;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @GetMapping("/api/test/db")
    public String testDatabase() {
        try {
            // 测试连接
            Connection conn = dataSource.getConnection();
            String dbName = conn.getCatalog();
            conn.close();

            // 执行简单查询
            String result = jdbcTemplate.queryForObject("SELECT '数据库连接成功'", String.class);

            return "连接成功！\n" +
                    "数据库：" + dbName + "\n" +
                    "测试查询：" + result;

        } catch (Exception e) {
            return "连接失败：\n" + e.getMessage();
        }
    }
}