package com.example.visaapplication.visaApplication.application.factory;

import com.example.visaapplication.common.exception.DomainException;
import com.example.visaapplication.visaApplication.domain.model.*;

import java.time.LocalDate;
import java.util.UUID;

public class VisaApplicationFactory {
    public static VisaApplication createVisaApplication(
            Applicant applicant, Passport passport, LocalDate applicationDate,
            String purposeOfVisit, LocalDate intendedArrivalDate, VisaFeeReceipt feeReceipt,
            String countryCode) throws DomainException {
        return new VisaApplication(
                mapToVisaApplicationId(null), applicant, passport,
                mapToVisaApplicationDate(applicationDate), purposeOfVisit,
                mapToVisaArrivalDate(intendedArrivalDate), feeReceipt, countryCode);
    }

    public static VisaApplicationId mapToVisaApplicationId(Long id) {
        return new VisaApplicationId(id);
    }

    public static VisaApplicationDate mapToVisaApplicationDate(LocalDate date) {
        return new VisaApplicationDate(date);
    }

    public static VisaArrivalDate mapToVisaArrivalDate(LocalDate date) {
        return new VisaArrivalDate(date);
    }
}
