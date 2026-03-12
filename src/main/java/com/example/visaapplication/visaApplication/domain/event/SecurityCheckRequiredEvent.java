package com.example.visaapplication.visaApplication.domain.event;

import com.example.visaapplication.visaApplication.domain.model.VisaApplication;
import lombok.Getter;
import org.springframework.context.ApplicationEvent;

@Getter
public class SecurityCheckRequiredEvent extends ApplicationEvent {
    private final VisaApplication visaApplication;

    public SecurityCheckRequiredEvent(Object source, VisaApplication visaApplication) {
        super(source);
        this.visaApplication = visaApplication;
    }
}
