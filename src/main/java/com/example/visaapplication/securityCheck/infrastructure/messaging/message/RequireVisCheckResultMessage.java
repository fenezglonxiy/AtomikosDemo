package com.example.visaapplication.securityCheck.infrastructure.messaging.message;

public record RequireVisCheckResultMessage(
        long securityCheckId
) {
}
