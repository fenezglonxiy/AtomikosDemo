package com.example.visaapplication.visaApplication.domain.model;

import com.example.visaapplication.common.exception.DomainException;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.experimental.Accessors;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

@RequiredArgsConstructor
@Accessors(fluent = true)
@Getter
public class VisaArrivalDate {
    private final LocalDate date;

    public void checkIfWithinAcceptanceRangeAfterApplicationDate(
            VisaApplicationDate applicationDate, VisaCountry country) throws DomainException {
        if (!date.isAfter(applicationDate.date())) {
            throw new DomainException("Intended arrival date should be after the application date.");
        }

        // TEMPORARY: should fetch from repository based on country code
        VisaArrivalAcceptanceRange range =
                new VisaArrivalAcceptanceRange(6, ChronoUnit.MONTHS);

        LocalDate maxArrivalDate = date.plus(range.amount(), range.unit());

        if (date.isAfter(maxArrivalDate)) {
            throw new DomainException("Intended arrival date should be within a reasonable range from the application date.");
        }
    }
}
