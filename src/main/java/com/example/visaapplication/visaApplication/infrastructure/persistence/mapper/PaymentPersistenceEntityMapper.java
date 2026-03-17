package com.example.visaapplication.visaApplication.infrastructure.persistence.mapper;

import com.example.visaapplication.visaApplication.domain.model.VisaFeeReceipt;
import com.example.visaapplication.visaApplication.infrastructure.persistence.entity.PaymentPersistenceEntity;

public class PaymentPersistenceEntityMapper {
    public static PaymentPersistenceEntity mapToPaymentEntity(VisaFeeReceipt visaFeeReceipt) {
        return new PaymentPersistenceEntity(
            visaFeeReceipt.id().value(), visaFeeReceipt.chargedAmount(), visaFeeReceipt.valid()
        );
    }
}
