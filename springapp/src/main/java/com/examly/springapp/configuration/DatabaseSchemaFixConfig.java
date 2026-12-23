package com.examly.springapp.configuration;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

@Component
public class DatabaseSchemaFixConfig implements ApplicationRunner {

    private static final Logger log = LoggerFactory.getLogger(DatabaseSchemaFixConfig.class);
    private final JdbcTemplate jdbcTemplate;

    public DatabaseSchemaFixConfig(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public void run(ApplicationArguments args) {
        try {
            jdbcTemplate.execute("ALTER TABLE users MODIFY COLUMN mfa_enabled BOOLEAN DEFAULT FALSE");
        } catch (Exception ignored) {}

        try {
            jdbcTemplate.execute("ALTER TABLE users MODIFY COLUMN security_clearance VARCHAR(50) NULL DEFAULT NULL");
        } catch (Exception ignored) {}

        try {
            jdbcTemplate.execute("ALTER TABLE documents MODIFY COLUMN security_classification VARCHAR(50) NULL DEFAULT NULL");
        } catch (Exception ignored) {}
    }
}
