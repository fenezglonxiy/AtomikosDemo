package com.example.visaapplication.visaApplication.domain.model;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.experimental.Accessors;

import java.time.LocalDate;

@RequiredArgsConstructor
@Accessors(fluent = true)
@Getter
public class VisaApplicationDate {
    private final LocalDate date;
}
