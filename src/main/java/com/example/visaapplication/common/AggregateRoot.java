package com.example.visaapplication.common;

import lombok.Getter;
import org.springframework.context.ApplicationEvent;

import java.util.ArrayList;
import java.util.List;

@Getter
public abstract class AggregateRoot<T> {
    private final T id;
    private final List<ApplicationEvent> domainEvents = new ArrayList<>();

    protected AggregateRoot(T id) {
        this.id = id;
    }

    protected void registerDomainEvent(ApplicationEvent event) {
        domainEvents.add(event);
    }

    public void clearDomainEvents() {
        domainEvents.clear();
    }
}
