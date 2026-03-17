package com.example.visaapplication.visaApplication.domain.factory;

import com.example.visaapplication.common.exception.DomainException;
import com.example.visaapplication.visaApplication.domain.model.Passport;
import com.example.visaapplication.visaApplication.domain.model.PassportNumber;
import com.example.visaapplication.visaApplication.infrastructure.persistence.entity.PassportPersistenceEntity;

public class PassportFactory {
    public static Passport mapToPassport(PassportPersistenceEntity entity) throws DomainException {
        return new Passport(
                mapToPassportNumber(entity.getNumber()),
                entity.getExpirationDate(), entity.getCountry());
    }

    public static PassportNumber mapToPassportNumber(String passportNumber)
            throws DomainException {
        return new PassportNumber(passportNumber);
    }
}
