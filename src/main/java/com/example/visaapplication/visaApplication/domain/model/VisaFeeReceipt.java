package com.example.visaapplication.visaApplication.domain.model;

import com.example.visaapplication.common.exception.DomainException;

import java.math.BigDecimal;

public record VisaFeeReceipt(VisaFeeReceiptId id, BigDecimal chargedAmount, boolean valid) {
    public void checkIfValid() throws DomainException {
        if (!valid) {
            throw new DomainException("A valid visa fee receipt is required.");
        }
    }
}
