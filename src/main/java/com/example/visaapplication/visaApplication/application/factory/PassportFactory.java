package com.example.visaapplication.visaApplication.application.factory;

import com.example.visaapplication.common.exception.DomainException;
import com.example.visaapplication.visaApplication.domain.model.Passport;
import com.example.visaapplication.visaApplication.domain.model.PassportNumber;
import com.example.visaapplication.visaApplication.infrastructure.entity.PassportEntity;

public class PassportFactory {
    public static Passport mapToPassport(PassportEntity entity) throws DomainException {
        return new Passport(
                mapToPassportNumber(entity.getNumber()),
                entity.getExpirationDate(), entity.getCountry());
    }

    public static PassportNumber mapToPassportNumber(String passportNumber)
            throws DomainException {
        return new PassportNumber(passportNumber);
    }
}
