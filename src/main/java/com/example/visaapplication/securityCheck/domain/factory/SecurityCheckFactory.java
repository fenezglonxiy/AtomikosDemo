package com.example.visaapplication.securityCheck.domain.factory;

import com.example.visaapplication.securityCheck.domain.model.SecurityCheck;
import com.example.visaapplication.securityCheck.domain.model.SecurityCheckId;

import java.util.UUID;

public class SecurityCheckFactory {
    public static SecurityCheck createSecurityCheck(
            long visaApplicationId,
            long passportId
    ) {
        return new SecurityCheck(
                mapToSecurityCheckId(generateUUID().timestamp()),
                visaApplicationId,
                passportId
        );
    }

    public static SecurityCheck mapToSecurityCheck(
            long id,
            long visaApplicationId,
            long passportId
    ) {
        return new SecurityCheck(
                mapToSecurityCheckId(id),
                visaApplicationId,
                passportId
        );
    }

    public static SecurityCheckId mapToSecurityCheckId(long id) {
        return new SecurityCheckId(id);
    }

    private static UUID generateUUID() {
        return UUID.randomUUID();
    }
}
