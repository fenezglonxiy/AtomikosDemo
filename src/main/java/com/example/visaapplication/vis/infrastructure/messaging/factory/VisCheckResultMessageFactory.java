package com.example.visaapplication.vis.infrastructure.messaging.factory;

import com.example.visaapplication.vis.infrastructure.messaging.message.VisCheckResultMessage;

public class VisCheckResultMessageFactory {
    public static VisCheckResultMessage createVisCheckResultMessage(
            long securityCheckId
    ) {
        return new VisCheckResultMessage(securityCheckId);
    }
}
