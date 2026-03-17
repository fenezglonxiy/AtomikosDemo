package com.example.visaapplication.securityCheck.application.consumer;

import com.example.visaapplication.securityCheck.application.service.SecurityCheckService;
import com.example.visaapplication.securityCheck.infrastructure.messaging.message.VisaApplicationCheckRequiredMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.jms.annotation.JmsListener;
import org.springframework.stereotype.Component;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.ObjectMapper;

@Component
@RequiredArgsConstructor
public class VisaApplicationConsumer {
    private final ObjectMapper objectMapper;

    private final SecurityCheckService securityCheckService;

    @JmsListener(destination = "${spring.jms.destination.security-check.require}")
    public void consumeVisaApplicationCheckRequiredMessage(String message) {
        try {
            VisaApplicationCheckRequiredMessage visaApplicationCheckRequiredMessage =
                    objectMapper.readValue(message, VisaApplicationCheckRequiredMessage.class);
            securityCheckService.processVisaApplicationSecurityCheck(
                    visaApplicationCheckRequiredMessage
            );
        } catch (JacksonException e) {
            throw new RuntimeException("Invalid VisaApplicationCheckRequiredMessage format");
        }
    }
}
