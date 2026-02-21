package com.business.project.configration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import org.springframework.orm.jpa.JpaVendorAdapter;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.orm.jpa.vendor.HibernateJpaVendorAdapter;

import javax.sql.DataSource;
import java.util.Properties;

@Configuration
public class PersistanceConfiguration {
    @Bean
    public DataSource dataSource(){
        DriverManagerDataSource dataSource = new DriverManagerDataSource();
        dataSource.setDriverClassName("com.mysql.cj.jdbc.Driver");
//        dataSource.setUrl("jdbc:mysql://localhost:3306/laplink");
        dataSource.setUrl("jdbc:mysql://localhost:3306/laplink?createDatabaseIfNotExist=true");
        dataSource.setPassword("sai2003kiran");
        dataSource.setUsername("root");
        return dataSource;
    }
    @Bean
    public LocalContainerEntityManagerFactoryBean entityManagerFactory(DataSource  dataSource)
    {
        LocalContainerEntityManagerFactoryBean factoryBean =new LocalContainerEntityManagerFactoryBean();
        factoryBean.setDataSource(dataSource);
        factoryBean.setPackagesToScan("com.business.project.entity");
        JpaVendorAdapter jpaVendorAdapter=new HibernateJpaVendorAdapter();
        factoryBean.setJpaVendorAdapter(jpaVendorAdapter);
        factoryBean.setJpaProperties(jpaProperties());
        return factoryBean;
    }

    public Properties jpaProperties(){
        Properties property = new Properties();
        property.setProperty("hibernate.dialect","org.hibernate.dialect.MySQL8Dialect");
        property.setProperty("hibernate.hbm2ddl.auto", "update");
        property.setProperty("hibernate.show_sql", "true");
        property.setProperty("hibernate.format_sql", "true");
        return property;
    }

}
