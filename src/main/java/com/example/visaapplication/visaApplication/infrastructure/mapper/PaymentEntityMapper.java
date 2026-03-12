package com.example.visaapplication.visaApplication.infrastructure.mapper;

import com.example.visaapplication.visaApplication.domain.model.VisaFeeReceipt;
import com.example.visaapplication.visaApplication.infrastructure.entity.PaymentEntity;

public class PaymentEntityMapper {
    public static PaymentEntity mapToPaymentEntity(VisaFeeReceipt visaFeeReceipt) {
        return new PaymentEntity(
            visaFeeReceipt.id().value(), visaFeeReceipt.chargedAmount(), visaFeeReceipt.valid()
        );
    }
}
