package com.example.visaapplication.visaApplication.application.storage;

import com.example.visaapplication.common.exception.DomainException;
import com.example.visaapplication.visaApplication.domain.factory.PassportFactory;
import com.example.visaapplication.visaApplication.domain.model.Passport;
import com.example.visaapplication.visaApplication.infrastructure.persistence.entity.PassportPersistenceEntity;
import com.example.visaapplication.visaApplication.infrastructure.persistence.repository.PassportPersistenceEntityRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class PassportStorage {
    private final PassportPersistenceEntityRepository passportPersistenceEntityRepository;

    public Passport findByNumber(String passportNumber) throws DomainException {
        PassportPersistenceEntity passportPersistenceEntity =
                passportPersistenceEntityRepository.findByNumber(passportNumber)
                        .orElseThrow(() -> new DomainException(
                                String.format(
                                        "Passport with number %s doesn't exist",
                                        passportNumber
                                )
                        ));
        return PassportFactory.mapToPassport(passportPersistenceEntity);
    }
}
