package org.example.config;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;

import javax.sql.DataSource;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

@Configuration
@PropertySource("classpath:application.properties")
public class Config {
    @Value("${db.url}")
    private String jdbcUrl;

    @Value("${db.username}")
    private String username;

    @Value("${db.password}")
    private String password;

    @Value("${db.driver}")
    private String driverClassName;

    @Value("${db.pool.size}")
    private int maximumPoolSize;

    @Value("${db.pool.minIdle}")
    private int minimumIdle;

    @Value("${db.pool.name}")
    private String poolName;

    @Value("${db.schema.file}")
    private String schemaFile;

    @Bean
    public HikariConfig dbConnectionPoolConfig() {
        HikariConfig config = new HikariConfig();

        config.setJdbcUrl(jdbcUrl);
        config.setUsername(username);
        config.setPassword(password);
        config.setMaximumPoolSize(maximumPoolSize);
        config.setMinimumIdle(minimumIdle);
        config.setPoolName(poolName);
        config.setDriverClassName(driverClassName);

        return config;
    }

    @Bean
    public DataSource dataSource(HikariConfig dbConnectionPoolConfig) {
        return new HikariDataSource(dbConnectionPoolConfig);
    }

    @Bean
    public Void initializeDatabase(DataSource dataSource) {
        Resource resource = new ClassPathResource("schema.sql");

        try (InputStream inputStream = resource.getInputStream();
            BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream));
            Connection conn = dataSource.getConnection();
            Statement stmt = conn.createStatement()) {

            StringBuilder sql = new StringBuilder();
            String line;

            while ((line = reader.readLine()) != null) {
                sql.append(line).append("\n");
            }

            stmt.execute(sql.toString());
            System.out.println("База данных инициализирована: таблица 'users' создана или уже существует");
        } catch (IOException e) {
            throw new RuntimeException("Не удалось прочитать schema.sql", e);
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка выполнения SQL-скрипта", e);
        }

        return null;
    }
}
