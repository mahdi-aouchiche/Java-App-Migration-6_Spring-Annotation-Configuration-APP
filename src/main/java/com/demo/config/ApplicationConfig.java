package com.demo.config;

import java.util.Properties;

import javax.sql.DataSource;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import org.springframework.orm.hibernate5.HibernateTransactionManager;
import org.springframework.orm.hibernate5.LocalSessionFactoryBean;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@Configuration
@EnableTransactionManagement
@ComponentScan(basePackages = "com.demo")
public class ApplicationConfig {
	
	// 1. DataSource Configuration (replaces <bean id="dataSource" ...>)
    @Bean
    public DataSource dataSource() {
        DriverManagerDataSource dataSource = new DriverManagerDataSource();
        dataSource.setDriverClassName("com.mysql.cj.jdbc.Driver");
        dataSource.setUrl("jdbc:mysql://localhost:3306/hibernate_db_Java_Annotation?createDatabaseIfNotExist=true");
        dataSource.setUsername("root");
        dataSource.setPassword("3306");
        return dataSource;
    }

    // 2. SessionFactory Configuration (replaces <bean id="sessionFactory" ...>)
    @Bean
    public LocalSessionFactoryBean sessionFactory(DataSource dataSource) {
        LocalSessionFactoryBean sessionFactory = new LocalSessionFactoryBean();
        
        // Inject the DataSource bean
        sessionFactory.setDataSource(dataSource);
                
        // Sets the packages where annotated @Entity classes are located.
        sessionFactory.setPackagesToScan("com.demo.entity");
        
        // Set Hibernate Properties
        Properties hibernateProperties = new Properties();
        hibernateProperties.setProperty("hibernate.dialect", "org.hibernate.dialect.MySQL8Dialect");
        hibernateProperties.setProperty("hibernate.hbm2ddl.auto", "update");
        hibernateProperties.setProperty("hibernate.show_sql", "true");
        hibernateProperties.setProperty("hibernate.format_sql", "true");
        
        // Second-Level Cache Properties
        hibernateProperties.setProperty("hibernate.cache.use_second_level_cache", "true");
        hibernateProperties.setProperty("hibernate.cache.region.factory_class", "org.hibernate.cache.jcache.JCacheRegionFactory");
        hibernateProperties.setProperty("hibernate.cache.use_query_cache", "true");
        hibernateProperties.setProperty("hibernate.javax.cache.provider", "org.ehcache.jsr107.EhcacheCachingProvider");
        hibernateProperties.setProperty("hibernate.javax.cache.missing_cache_strategy", "create");

        sessionFactory.setHibernateProperties(hibernateProperties);
        
        return sessionFactory;
    }

    // 3. Transaction Manager (replaces <bean id="transactionManager" ...>)
    @Bean
    public HibernateTransactionManager transactionManager(LocalSessionFactoryBean sessionFactory) {
        HibernateTransactionManager transactionManager = new HibernateTransactionManager();
        
        // Inject the SessionFactory bean
        // We use getObject() because sessionFactory is a FactoryBean, and we need the actual SessionFactory object it produces
        transactionManager.setSessionFactory(sessionFactory.getObject()); 
        
        return transactionManager;
    }
}