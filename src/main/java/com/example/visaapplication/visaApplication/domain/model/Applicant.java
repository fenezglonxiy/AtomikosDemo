package com.example.visaapplication.visaApplication.domain.model;

import java.util.Date;

public record Applicant(
        ApplicantId applicantId, String fullName, Date dateOfBirth, Address address,
        String nationality) {
}
