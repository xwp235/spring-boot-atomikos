package com.jojo.boot.springbootatomikos;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AccountService {

    public AccountService(JdbcTemplate jdbcTemplate1 , JdbcTemplate jdbcTemplate2) {
        this.jdbcTemplate1 = jdbcTemplate1;
        this.jdbcTemplate2 = jdbcTemplate2;
    }

    private final JdbcTemplate jdbcTemplate1;

    private final JdbcTemplate jdbcTemplate2;

    @Transactional
    public void createAccounts() {
        jdbcTemplate1.update("INSERT INTO account1 (username) VALUES (?)", "pg_user_5");
        jdbcTemplate2.update("INSERT INTO account2 (nickname) VALUES (?)", "pg_user_6");

        // 模拟异常触发回滚
//        if (true) throw new RuntimeException("分布式事务测试失败");
    }
}
