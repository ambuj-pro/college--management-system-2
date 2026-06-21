package com.college.config;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.env.EnvironmentPostProcessor;
import org.springframework.core.env.ConfigurableEnvironment;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * EnvironmentPostProcessor that ensures the configured MySQL database exists
 * before Spring Boot configures the DataSource. It reads `spring.datasource.*`
 * properties and runs `CREATE DATABASE IF NOT EXISTS <db>`.
 */
public class DatabaseCreator implements EnvironmentPostProcessor {

    @Override
    public void postProcessEnvironment(ConfigurableEnvironment env, SpringApplication application) {
        String url = env.getProperty("spring.datasource.url");
        String user = env.getProperty("spring.datasource.username");
        String pass = env.getProperty("spring.datasource.password");

        if (url == null || user == null) {
            return;
        }

        String dbName = extractDatabaseName(url);
        if (dbName == null || dbName.isBlank()) {
            return;
        }

        String baseUrl = stripDatabaseFromUrl(url);

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            try (Connection conn = DriverManager.getConnection(baseUrl, user, pass);
                 Statement st = conn.createStatement()) {
                String sql = String.format("CREATE DATABASE IF NOT EXISTS `%s` DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci", dbName);
                st.executeUpdate(sql);
                System.out.println("DatabaseCreator: ensured database exists: " + dbName);
            }
        } catch (Exception e) {
            System.err.println("DatabaseCreator: failed to create/verify database '" + dbName + "': " + e.getMessage());
        }
    }

    private String extractDatabaseName(String jdbcUrl) {
        Pattern p = Pattern.compile("jdbc:mysql://[^/]+/([^?]+)(?:\\?.*)?");
        Matcher m = p.matcher(jdbcUrl);
        if (m.find()) {
            String group = m.group(1);
            // in case parameters got included, strip after first non-db char
            int idx = group.indexOf('?');
            return (idx == -1) ? group : group.substring(0, idx);
        }
        return null;
    }

    private String stripDatabaseFromUrl(String jdbcUrl) {
        int idx = jdbcUrl.indexOf("/", "jdbc:mysql://".length());
        String withoutDb = (idx == -1) ? jdbcUrl : jdbcUrl.substring(0, idx);
        int q = withoutDb.indexOf('?');
        return (q == -1) ? withoutDb : withoutDb.substring(0, q);
    }
}
