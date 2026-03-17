package com.example.visaapplication.visaApplication.infrastructure.persistence.mapper;

import com.example.visaapplication.visaApplication.domain.model.Applicant;
import com.example.visaapplication.visaApplication.infrastructure.persistence.entity.ApplicantPersistenceEntity;

public class ApplicantPersistenceEntityMapper {
    public static ApplicantPersistenceEntity mapToApplicantEntity(Applicant applicant) {
        return new ApplicantPersistenceEntity(
                applicant.applicantId().value(), applicant.fullName(), applicant.dateOfBirth(),
                applicant.nationality(),
                AddressPersistenceEntityMapper.mapToAddressEntity(applicant.address())
        );
    }
}
