package com.example.visaapplication.vis.infrastructure.messaging.message;

public record VisCheckRequiredMessage(
        long securityCheckId,
        String responseDestination
) {
}
