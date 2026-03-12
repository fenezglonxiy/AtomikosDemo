package com.example.visaapplication.visaApplication.domain.model;

import com.example.visaapplication.common.exception.DomainException;

public enum VisaType {
    BUSINESS, TOURIST, EDUCATION, MEDICAL;

    public static VisaType getTypeByPurposeOfVisit(String purposeOfVisit) throws DomainException {
        for (VisaType type : VisaType.values()) {
            if (type.toString().equalsIgnoreCase(purposeOfVisit)) {
                return type;
            }
        }

        throw new DomainException(
                String.format("The purpose of visit %s is not allowed", purposeOfVisit)
        );
    }
}
