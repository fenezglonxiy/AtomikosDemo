package com.example.visaapplication.securityCheck.infrastructure.messaging.message;

public record VisaApplicationCheckRequiredMessage(
        long passportId,
        long visaApplicationId,
        String countryCode,
        String responseDestination
) {
}
