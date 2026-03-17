package com.example.visaapplication.securityCheck.infrastructure.messaging.message;

public record RequireVisCheckMessage(
        long securityCheckId,
        long visaApplicationId,
        String responseDestination
) {
}
