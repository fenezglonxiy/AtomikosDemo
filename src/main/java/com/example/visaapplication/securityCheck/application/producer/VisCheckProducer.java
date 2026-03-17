package com.example.visaapplication.securityCheck.application.producer;

import com.example.visaapplication.securityCheck.domain.model.SecurityCheck;
import com.example.visaapplication.securityCheck.infrastructure.messaging.message.RequireVisCheckMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jms.core.JmsClient;
import org.springframework.stereotype.Service;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.ObjectMapper;

@Service
@RequiredArgsConstructor
public class VisCheckProducer {
    @Value("${spring.jms.destination.vis-check.require}")
    private String requireVisCheckDestination;

    @Value("${spring.jms.destination.vis-check.result}")
    private String visCheckResultDestination;

    private final JmsClient jmsClient;
    private final ObjectMapper objectMapper;

    public void produceRequireVisCheckMessage(SecurityCheck securityCheck) {
        RequireVisCheckMessage message = new RequireVisCheckMessage(
                securityCheck.getId().value(),
                securityCheck.getVisaApplicationId(),
                visCheckResultDestination
        );

        try {
            jmsClient
                    .destination(requireVisCheckDestination)
                    .send(
                            objectMapper.writeValueAsString(message)
                    );
        } catch (JacksonException e) {
            throw new RuntimeException(e);
        }
    }
}
