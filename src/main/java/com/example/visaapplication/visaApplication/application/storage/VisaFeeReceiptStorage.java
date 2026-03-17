package com.example.visaapplication.visaApplication.application.storage;

import com.example.visaapplication.common.exception.DomainException;
import com.example.visaapplication.visaApplication.domain.factory.VisaFeeReceiptFactory;
import com.example.visaapplication.visaApplication.domain.model.VisaFeeReceipt;
import com.example.visaapplication.visaApplication.infrastructure.persistence.entity.PaymentPersistenceEntity;
import com.example.visaapplication.visaApplication.infrastructure.persistence.repository.PaymentPersistenceEntityRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class VisaFeeReceiptStorage {
    private final PaymentPersistenceEntityRepository paymentPersistenceEntityRepository;

    public VisaFeeReceipt findById(long feeReceiptId) throws DomainException {
        PaymentPersistenceEntity paymentPersistenceEntity =
                paymentPersistenceEntityRepository.findById(feeReceiptId)
                        .orElseThrow(() -> new DomainException(
                                String.format(
                                        "Payment with id %s doesn't exist",
                                        feeReceiptId
                                )
                        ));
        return VisaFeeReceiptFactory.mapToVisaFeeReceipt(paymentPersistenceEntity);
    }
}
