package com.example.visaapplication.securityCheck.application.storage;

import com.example.visaapplication.common.exception.DomainException;
import com.example.visaapplication.securityCheck.domain.factory.SecurityCheckFactory;
import com.example.visaapplication.securityCheck.domain.model.SecurityCheck;
import com.example.visaapplication.securityCheck.domain.model.SecurityCheckId;
import com.example.visaapplication.securityCheck.infrastructure.persistence.entity.SecurityCheckPersistenceEntity;
import com.example.visaapplication.securityCheck.infrastructure.persistence.mapper.SecurityCheckPersistenceEntityMapper;
import com.example.visaapplication.securityCheck.infrastructure.persistence.repository.SecurityCheckPersistenceEntityRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class SecurityCheckStorage {
    private final SecurityCheckPersistenceEntityRepository repository;

    public SecurityCheckPersistenceEntity save(SecurityCheck securityCheck) {
        SecurityCheckPersistenceEntity persistenceEntity =
                SecurityCheckPersistenceEntityMapper
                        .mapToSecurityCheckPersistenceEntity(securityCheck);
        return repository.save(persistenceEntity);
    }

    public SecurityCheck findById(long id) throws DomainException {
        Optional<SecurityCheckPersistenceEntity> maybeEntity = repository
                .findById(id);

        if (maybeEntity.isEmpty()) {
            throw new DomainException(
                    String.format(
                            "SecurityCheck with id %d does not exist",
                            id
                    )
            );
        }

        SecurityCheckPersistenceEntity entity = maybeEntity.get();

        return SecurityCheckFactory.mapToSecurityCheck(
                entity.getId(),
                entity.getVisaApplicationId(),
                entity.getPassportId()
        );
    }
}
