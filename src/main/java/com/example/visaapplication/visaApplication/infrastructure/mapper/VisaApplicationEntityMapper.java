package com.example.visaapplication.visaApplication.infrastructure.mapper;

import com.example.visaapplication.visaApplication.domain.model.VisaApplication;
import com.example.visaapplication.visaApplication.infrastructure.entity.VisaApplicationEntity;

public class VisaApplicationEntityMapper {
    public static VisaApplicationEntity mapToVisaApplicationEntity(
            VisaApplication visaApplication
    ) {
        return new VisaApplicationEntity(
                visaApplication.getId().value(),
                ApplicantEntityMapper.mapToApplicantEntity(visaApplication.applicant()),
                PassportEntityMapper.mapToPassportEntity(visaApplication.passport()),
                visaApplication.applicationDate().date(),
                visaApplication.intendedArrivalDate().date(),
                visaApplication.type().toString(), visaApplication.status().toString(),
                visaApplication.country().toString(),
                PaymentEntityMapper.mapToPaymentEntity(visaApplication.feeReceipt())
        );
    }
}
