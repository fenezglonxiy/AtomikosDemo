package com.example.visaapplication.visaApplication.application.storage;

import com.example.visaapplication.visaApplication.domain.model.VisaApplication;
import com.example.visaapplication.visaApplication.infrastructure.persistence.entity.VisaApplicationPersistenceEntity;
import com.example.visaapplication.visaApplication.infrastructure.persistence.mapper.VisaApplicationPersistenceEntityMapper;
import com.example.visaapplication.visaApplication.infrastructure.persistence.repository.VisaApplicationPersistenceEntityRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class VisaApplicationStorage {
    private final VisaApplicationPersistenceEntityRepository
            visaApplicationPersistenceEntityRepository;

    public VisaApplicationPersistenceEntity save(VisaApplication visaApplication) {
        VisaApplicationPersistenceEntity entity =
                VisaApplicationPersistenceEntityMapper.mapToVisaApplicationEntity(visaApplication);
        return visaApplicationPersistenceEntityRepository.save(entity);
    }
}
