package com.example.visaapplication.vis.application.consumer;

import com.example.visaapplication.vis.application.service.VisCheckService;
import com.example.visaapplication.vis.infrastructure.messaging.message.VisCheckRequiredMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.jms.annotation.JmsListener;
import org.springframework.stereotype.Service;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.ObjectMapper;

@Service
@RequiredArgsConstructor
public class VisCheckConsumer {
    private final ObjectMapper objectMapper;

    private final VisCheckService visCheckService;

    @JmsListener(destination = "${spring.jms.destination.vis-check.require}")
    public void consumeVisCheckRequiredMessage(String message) {
        try {
            VisCheckRequiredMessage visCheckRequiredMessage =
                    objectMapper.readValue(message, VisCheckRequiredMessage.class);
            visCheckService.processVisCheck(visCheckRequiredMessage);
        } catch (JacksonException e) {
            throw new RuntimeException("Invalid VisCheckRequiredMessage format");
        }
    }
}
