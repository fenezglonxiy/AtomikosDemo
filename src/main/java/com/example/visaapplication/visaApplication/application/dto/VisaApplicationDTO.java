package com.example.visaapplication.visaApplication.application.dto;

import java.time.LocalDate;

public record VisaApplicationDTO(long applicantId, String passportNumber,
                                 LocalDate intendedArrivalDate, String purposeOfVisit,
                                 long feeReceiptId, String countryCode) {
}