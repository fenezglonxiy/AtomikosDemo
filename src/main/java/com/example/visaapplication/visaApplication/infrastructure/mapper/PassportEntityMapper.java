package com.example.visaapplication.visaApplication.infrastructure.mapper;

import com.example.visaapplication.visaApplication.domain.model.Passport;
import com.example.visaapplication.visaApplication.infrastructure.entity.PassportEntity;

public class PassportEntityMapper {
    public static PassportEntity mapToPassportEntity(Passport passport) {
        return new PassportEntity(
                passport.number().value(), passport.expirationDate(), passport.country()
        );
    }
}
