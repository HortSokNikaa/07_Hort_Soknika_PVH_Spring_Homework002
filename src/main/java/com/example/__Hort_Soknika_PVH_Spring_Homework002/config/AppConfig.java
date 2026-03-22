package com.example.__Hort_Soknika_PVH_Spring_Homework002.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

import javax.sql.DataSource;

@Configuration
public class AppConfig {
    @Bean
   public DataSource dataSource (){
        DriverManagerDataSource driverManagerDataSource = new DriverManagerDataSource();
        driverManagerDataSource.setDriverClassName("org.postgresql.Driver");
        driverManagerDataSource.setUrl("jdbc:postgresql://localhost:5432/homework002");
        driverManagerDataSource.setUsername("postgres");
        driverManagerDataSource.setPassword("password123");
        return driverManagerDataSource;
    }

}
