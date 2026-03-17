package com.example.visaapplication.vis.application.service;

import com.example.visaapplication.vis.application.producer.VisCheckResultProducer;
import com.example.visaapplication.vis.infrastructure.messaging.message.VisCheckRequiredMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class VisCheckService {
    private final VisCheckResultProducer visCheckResultProducer;

    @Transactional
    public void processVisCheck(VisCheckRequiredMessage message) {
        // Fetch the visa application using the visaApplicationId in VisCheckRequiredMessage
        // and perform checking logic.
        visCheckResultProducer.produceVisCheckResultMessage(
                message.securityCheckId(),
                message.responseDestination()
        );
    }
}
