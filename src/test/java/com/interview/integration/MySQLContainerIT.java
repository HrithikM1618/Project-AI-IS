package com.interview.integration;

import java.sql.Connection;
import java.sql.DriverManager;

import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfSystemProperty;
import org.testcontainers.containers.MySQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

@Testcontainers
// Only run if Docker is available (optional safeguard) - tests will be skipped otherwise
@EnabledIfSystemProperty(named = "docker.available", matches = "true")
public class MySQLContainerIT {

    @Container
    @SuppressWarnings("resource")
    public static MySQLContainer<?> mysql = new MySQLContainer<>("mysql:8.0.33")
            .withDatabaseName("testdb")
            .withUsername("test")
            .withPassword("test");

    @Test
    void containerStartsAndAllowsConnection() throws Exception {
        String url = mysql.getJdbcUrl();
        try (Connection c = DriverManager.getConnection(url, mysql.getUsername(), mysql.getPassword())) {
            assertTrue(c.isValid(2));
        }
    }
}
