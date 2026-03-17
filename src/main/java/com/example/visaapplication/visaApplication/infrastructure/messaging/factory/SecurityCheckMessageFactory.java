package com.example.visaapplication.visaApplication.infrastructure.messaging.factory;

import com.example.visaapplication.visaApplication.infrastructure.messaging.message.RequireSecurityCheckMessage;

public class SecurityCheckMessageFactory {
    public static RequireSecurityCheckMessage createSecurityCheckRequiredMessage(
            long visaApplicationId, String countryCode, String responseDestination
    ) {
        return new RequireSecurityCheckMessage(
                visaApplicationId, countryCode, responseDestination
        );
    }
}
