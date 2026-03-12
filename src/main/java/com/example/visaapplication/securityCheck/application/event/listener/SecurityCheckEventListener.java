package com.example.visaapplication.securityCheck.application.event.listener;

import com.example.visaapplication.visaApplication.domain.event.SecurityCheckRequiredEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class SecurityCheckEventListener {
    @EventListener
    public void handleSecurityCheckRequiredEvent(SecurityCheckRequiredEvent event) {
        System.out.println("Obtained SecurityCheckRequiredEvent");
    }
}
