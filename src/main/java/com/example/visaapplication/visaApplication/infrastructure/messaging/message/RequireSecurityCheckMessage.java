package com.example.visaapplication.visaApplication.infrastructure.messaging.message;

public record RequireSecurityCheckMessage(
        long visaApplicationId, String countryCode, String responseDestination
) {
}
