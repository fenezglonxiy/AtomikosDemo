package com.example.visaapplication.vis.application.producer;

import com.example.visaapplication.vis.infrastructure.messaging.factory.VisCheckResultMessageFactory;
import lombok.RequiredArgsConstructor;
import org.springframework.jms.core.JmsClient;
import org.springframework.stereotype.Service;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.ObjectMapper;

@Service
@RequiredArgsConstructor
public class VisCheckResultProducer {
    private final JmsClient jmsClient;
    private final ObjectMapper objectMapper;

    public void produceVisCheckResultMessage(
            long securityCheckId,
            String destination
    ) {
        jmsClient
                .destination(destination)
                .send(
                        objectMapper
                                .writeValueAsString(
                                        VisCheckResultMessageFactory
                                                .createVisCheckResultMessage(securityCheckId)
                                )
                );
    }
}
