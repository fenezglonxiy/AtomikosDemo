package com.example.visaapplication.visaApplication.domain.factory;

import com.example.visaapplication.visaApplication.domain.model.VisaFeeReceipt;
import com.example.visaapplication.visaApplication.domain.model.VisaFeeReceiptId;
import com.example.visaapplication.visaApplication.infrastructure.persistence.entity.PaymentPersistenceEntity;

public class VisaFeeReceiptFactory {
    public static VisaFeeReceipt mapToVisaFeeReceipt(PaymentPersistenceEntity entity) {
        return new VisaFeeReceipt(mapToVisaFeeReceiptId(entity.getId()), entity.getChargedAmount(),
                entity.isValid());
    }

    public static VisaFeeReceiptId mapToVisaFeeReceiptId(Long value) {
        return new VisaFeeReceiptId(value);
    }
}
