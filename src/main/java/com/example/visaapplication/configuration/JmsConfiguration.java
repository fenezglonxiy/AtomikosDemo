package com.example.visaapplication.configuration;

import com.atomikos.jms.AtomikosConnectionFactoryBean;
import jakarta.jms.ConnectionFactory;
import jakarta.jms.JMSException;
import org.apache.activemq.artemis.jms.client.ActiveMQXAConnectionFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jms.annotation.EnableJms;
import org.springframework.jms.core.JmsTemplate;
import tools.jackson.databind.ObjectMapper;

@Configuration
@EnableJms
public class JmsConfiguration {
    @Value("${spring.artemis.broker-url}")
    private String connectionFactoryBrokerUrl;

    @Value("${spring.artemis.user}")
    private String connectionFactoryUser;

    @Value("${spring.artemis.password}")
    private String connectionFactoryPassword;

    @Value("${spring.jta.atomikos.connectionfactory.local-transaction-mode}")
    private boolean connectionFactoryLocalTransactionMode;

    @Value("${spring.jta.atomikos.connectionfactory.unique-resource-name}")
    private String connectionFactoryUniqueResourceName;

    @Bean
    public ObjectMapper jmsObjectMapper() {
        return new ObjectMapper();
    }

    @Bean
    public ConnectionFactory atomikosConnectionFactory() throws JMSException {
        ActiveMQXAConnectionFactory activeMQXAConnectionFactory = new ActiveMQXAConnectionFactory();
        activeMQXAConnectionFactory.setBrokerURL(connectionFactoryBrokerUrl);
        activeMQXAConnectionFactory.setUser(connectionFactoryUser);
        activeMQXAConnectionFactory.setPassword(connectionFactoryPassword);
        AtomikosConnectionFactoryBean connectionFactory = new AtomikosConnectionFactoryBean();
        connectionFactory.setLocalTransactionMode(connectionFactoryLocalTransactionMode);
        connectionFactory.setUniqueResourceName(connectionFactoryUniqueResourceName);
        connectionFactory.setXaConnectionFactory(activeMQXAConnectionFactory);
        return connectionFactory;
    }

    @Bean
    public JmsTemplate jmsTemplate(ConnectionFactory atomikosConnectionFactory) {
        return new JmsTemplate(atomikosConnectionFactory);
    }
}
