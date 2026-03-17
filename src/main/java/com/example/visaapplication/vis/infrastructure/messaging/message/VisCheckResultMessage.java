package com.example.visaapplication.vis.infrastructure.messaging.message;

public record VisCheckResultMessage(
        long securityCheckId
        // Other fields representing checking result.
) {
}
