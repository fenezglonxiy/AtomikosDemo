package com.example.visaapplication.visaApplication.application.producer;

import com.example.visaapplication.visaApplication.infrastructure.messaging.factory.SecurityCheckMessageFactory;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jms.core.JmsClient;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.ObjectMapper;

@Service
@RequiredArgsConstructor
public class SecurityCheckProducer {
    private final JmsClient jmsClient;
    private final ObjectMapper objectMapper;

    @Value("${spring.jms.destination.security-check.require}")
    private String securityCheckRequireDestination;

    public void produceSecurityCheckRequiredEvent(
            long visaApplicationId, String countryCode
    ) {
        try {
            jmsClient
                    .destination(securityCheckRequireDestination)
                    .send(
                            objectMapper.writeValueAsString(
                                    SecurityCheckMessageFactory
                                            .createSecurityCheckRequiredMessage(
                                                    visaApplicationId,
                                                    countryCode,
                                                    ""
                                            )
                            )
                    );
        } catch (JacksonException e) {
            throw new RuntimeException(e);
        }
    }
}
