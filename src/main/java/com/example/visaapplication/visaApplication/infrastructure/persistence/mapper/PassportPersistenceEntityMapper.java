package com.example.visaapplication.visaApplication.infrastructure.persistence.mapper;

import com.example.visaapplication.visaApplication.domain.model.Passport;
import com.example.visaapplication.visaApplication.infrastructure.persistence.entity.PassportPersistenceEntity;

public class PassportPersistenceEntityMapper {
    public static PassportPersistenceEntity mapToPassportEntity(Passport passport) {
        return new PassportPersistenceEntity(
                passport.number().value(), passport.expirationDate(), passport.country()
        );
    }
}
