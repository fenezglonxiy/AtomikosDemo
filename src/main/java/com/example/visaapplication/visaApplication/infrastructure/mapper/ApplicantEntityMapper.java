package com.example.visaapplication.visaApplication.infrastructure.mapper;

import com.example.visaapplication.visaApplication.domain.model.Applicant;
import com.example.visaapplication.visaApplication.infrastructure.entity.ApplicantEntity;

public class ApplicantEntityMapper {
    public static ApplicantEntity mapToApplicantEntity(Applicant applicant) {
        return new ApplicantEntity(
                applicant.applicantId().value(), applicant.fullName(), applicant.dateOfBirth(),
                applicant.nationality(),
                AddressEntityMapper.mapToAddressEntity(applicant.address())
        );
    }
}
