package com.example.visaapplication.visaApplication.infrastructure.persistence.repository;

import com.example.visaapplication.visaApplication.infrastructure.persistence.entity.VisaApplicationPersistenceEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VisaApplicationPersistenceEntityRepository
        extends JpaRepository<VisaApplicationPersistenceEntity, Long> {
}
