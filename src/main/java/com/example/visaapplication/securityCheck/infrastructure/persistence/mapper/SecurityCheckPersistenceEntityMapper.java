package com.example.visaapplication.securityCheck.infrastructure.persistence.mapper;

import com.example.visaapplication.securityCheck.domain.model.SecurityCheck;
import com.example.visaapplication.securityCheck.infrastructure.persistence.entity.SecurityCheckPersistenceEntity;

public class SecurityCheckPersistenceEntityMapper {
    public static SecurityCheckPersistenceEntity mapToSecurityCheckPersistenceEntity(
            SecurityCheck securityCheck
    ) {
        return SecurityCheckPersistenceEntity.builder()
                .id(securityCheck.getId().value())
                .visaApplicationId(securityCheck.getVisaApplicationId())
                .build();
    }
}
