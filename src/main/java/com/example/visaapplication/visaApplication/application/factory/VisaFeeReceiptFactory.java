package com.example.visaapplication.visaApplication.application.factory;

import com.example.visaapplication.visaApplication.domain.model.VisaFeeReceipt;
import com.example.visaapplication.visaApplication.domain.model.VisaFeeReceiptId;
import com.example.visaapplication.visaApplication.infrastructure.entity.PaymentEntity;

public class VisaFeeReceiptFactory {
    public static VisaFeeReceipt mapToVisaFeeReceipt(PaymentEntity entity) {
        return new VisaFeeReceipt(mapToVisaFeeReceiptId(entity.getId()), entity.getChargedAmount(),
                entity.isValid());
    }

    public static VisaFeeReceiptId mapToVisaFeeReceiptId(Long value) {
        return new VisaFeeReceiptId(value);
    }
}
