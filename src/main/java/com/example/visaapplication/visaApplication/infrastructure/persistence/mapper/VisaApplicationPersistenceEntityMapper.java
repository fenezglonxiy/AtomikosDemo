package com.example.visaapplication.visaApplication.infrastructure.persistence.mapper;

import com.example.visaapplication.visaApplication.domain.model.VisaApplication;
import com.example.visaapplication.visaApplication.infrastructure.persistence.entity.VisaApplicationPersistenceEntity;

public class VisaApplicationPersistenceEntityMapper {
    public static VisaApplicationPersistenceEntity mapToVisaApplicationEntity(
            VisaApplication visaApplication
    ) {
        return new VisaApplicationPersistenceEntity(
                visaApplication.getId().value(),
                ApplicantPersistenceEntityMapper.mapToApplicantEntity(visaApplication.applicant()),
                PassportPersistenceEntityMapper.mapToPassportEntity(visaApplication.passport()),
                visaApplication.applicationDate().date(),
                visaApplication.intendedArrivalDate().date(),
                visaApplication.type().toString(), visaApplication.status().toString(),
                visaApplication.country().toString(),
                PaymentPersistenceEntityMapper.mapToPaymentEntity(visaApplication.feeReceipt())
        );
    }
}
