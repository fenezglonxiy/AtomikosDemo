package com.example.visaapplication.securityCheck.application.consumer;

import com.example.visaapplication.securityCheck.application.service.SecurityCheckService;
import com.example.visaapplication.securityCheck.infrastructure.messaging.message.RequireVisCheckResultMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.jms.annotation.JmsListener;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

@Service
@RequiredArgsConstructor
public class VisCheckResultConsumer {
    private final ObjectMapper objectMapper;

    private final SecurityCheckService securityCheckService;

    @JmsListener(destination = "${spring.jms.destination.vis-check.result}")
    public void consumeRequireVisCheckResultMessage(
            String message
    ) {
        try {
            RequireVisCheckResultMessage requireVisCheckResultMessage =
                    objectMapper.readValue(message, RequireVisCheckResultMessage.class);
            securityCheckService.updateVisCheckResult(requireVisCheckResultMessage);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }
}
