package org.example;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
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
public class Config {

    @Bean
    public HikariConfig dbConnectionPoolConfig() {
        HikariConfig config = new HikariConfig();

        config.setJdbcUrl("jdbc:postgresql://localhost:5433/pgsdb");
        config.setUsername("pgsuser");
        config.setPassword("pgspw");
        config.setMaximumPoolSize(10);
        config.setMinimumIdle(2);
        config.setPoolName("DemoHikariCP");
        config.setDriverClassName("org.postgresql.Driver");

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

    @Bean
    public UserDao userDao(DataSource dataSource) {
        return new UserDaoImpl(dataSource);
    }

    @Bean
    public UserService userService(UserDao userDao) {
        return new UserServiceImpl(userDao);
    }
}
