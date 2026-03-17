package com.example.visaapplication.configuration;

import com.atomikos.jdbc.AtomikosDataSourceBean;
import org.hibernate.engine.transaction.jta.platform.internal.AtomikosJtaPlatform;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.jpa.EntityManagerFactoryBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.orm.jpa.vendor.HibernateJpaVendorAdapter;

import javax.sql.DataSource;
import java.util.HashMap;
import java.util.Map;

@Configuration
@EnableJpaRepositories(
        entityManagerFactoryRef = "visaApplicationEntityManagerFactory",
        transactionManagerRef = "jtaTransactionManager",
        basePackages = "com.example.visaapplication.visaApplication"
)
public class VisaApplicationDataSourceConfiguration {
    @Bean(name = "visaApplicationDataSource")
    @ConfigurationProperties(prefix = "spring.datasource.visa-application")
    public DataSource dataSource() {
        return new AtomikosDataSourceBean();
    }

    public Map<String, Object> entityManagerFactoryProperties() {
        Map<String, Object> props = new HashMap<>();
        props.put("hibernate.hbm2ddl.auto", "none");
        props.put("hibernate.dialect", "org.hibernate.dialect.MySQLDialect");
        props.put("hibernate.show_sql", "true");
        props.put("hibernate.format_sql", "true");
        props.put("hibernate.transaction.jta.platform", AtomikosJtaPlatform.class.getName());
        props.put("jakarta.persistence.transactionType", "JTA");
        return props;
    }

    @Bean(name = "visaApplicationEntityManagerFactoryBuilder")
    public EntityManagerFactoryBuilder entityManagerFactoryBuilder() {
        return new EntityManagerFactoryBuilder(
                new HibernateJpaVendorAdapter(),
                (dummy) -> entityManagerFactoryProperties(),
                null
        );
    }

    @Bean(name = "visaApplicationEntityManagerFactory")
    public LocalContainerEntityManagerFactoryBean entityManagerFactory(
            @Qualifier("visaApplicationEntityManagerFactoryBuilder")
            EntityManagerFactoryBuilder builder,
            @Qualifier("visaApplicationDataSource") DataSource dataSource
    ) {
        return builder
                .dataSource(dataSource)
                .properties(entityManagerFactoryProperties())
                .packages("com.example.visaapplication.visaApplication")
                .persistenceUnit("visaApplicationDb")
                .build();
    }
}
