package com.example.onboarding.config;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.StatementCallback;
import org.springframework.stereotype.Component;

@Component
@Order(0)
public class UserTableMigrator implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(UserTableMigrator.class);

    private final JdbcTemplate jdbcTemplate;

    public UserTableMigrator(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public void run(String... args) {
        if (!tableExists()) {
            return;
        }
        String ddl = jdbcTemplate.queryForObject(
                "SELECT sql FROM sqlite_master WHERE type='table' AND name='user_accounts'",
                String.class
        );
        if (ddl == null) {
            return;
        }
        if (!ddl.contains("CHECK") || ddl.contains("ADMIN")) {
            return;
        }
        log.info("Detected legacy user_accounts table definition. Rebuilding to support ADMIN role.");
        rebuildUserTable();
    }

    private boolean tableExists() {
        Integer count = jdbcTemplate.queryForObject(
                "SELECT COUNT(1) FROM sqlite_master WHERE type='table' AND name='user_accounts'",
                Integer.class
        );
        return count != null && count > 0;
    }

    private void rebuildUserTable() {
        jdbcTemplate.execute((StatementCallback<Void>) statement -> {
            Connection connection = statement.getConnection();
            boolean originalAutoCommit = connection.getAutoCommit();
            try {
                connection.setAutoCommit(false);
                try (Statement stmt = connection.createStatement()) {
                    stmt.execute("PRAGMA foreign_keys=off");
                    stmt.execute("CREATE TABLE user_accounts_new (" +
                            "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                            "username TEXT NOT NULL UNIQUE, " +
                            "password_hash TEXT NOT NULL, " +
                            "access_level TEXT NOT NULL" +
                            ")");
                    stmt.execute("INSERT INTO user_accounts_new (id, username, password_hash, access_level) " +
                            "SELECT id, username, password_hash, access_level FROM user_accounts");
                    stmt.execute("DROP TABLE user_accounts");
                    stmt.execute("ALTER TABLE user_accounts_new RENAME TO user_accounts");
                    stmt.execute("PRAGMA foreign_keys=on");
                }
                connection.commit();
                log.info("Successfully rebuilt user_accounts table.");
            } catch (SQLException ex) {
                connection.rollback();
                throw ex;
            } finally {
                connection.setAutoCommit(originalAutoCommit);
            }
            return null;
        });
    }
}
