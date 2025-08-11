package com.example.demo.dbconfiguration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

import javax.sql.DataSource;
import java.sql.DriverManager;

@org.springframework.context.annotation.Configuration
@ComponentScan(basePackages = "com.example.demo.model")
public class Configuration {

    @Bean
    public DataSource dataSource(){

        DriverManagerDataSource ds = new DriverManagerDataSource();
        ds.setDriverClassName("org.h2.Driver");
        ds.setUrl("jdbc:h2:mem:testb;DB_CLOSE_DELAY=-1;DB_CLOSE_ON_EXIT=FALSE");
        ds.setUsername("admin");
        ds.setPassword("admin");

        return ds;
    }


    @Bean
    public NamedParameterJdbcTemplate namedParameterJdbcTemplate(){

        return new NamedParameterJdbcTemplate(dataSource());
    }

}
