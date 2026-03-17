package com.example.visaapplication.securityCheck.infrastructure.persistence.repository;

import com.example.visaapplication.securityCheck.infrastructure.persistence.entity.SecurityCheckPersistenceEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SecurityCheckPersistenceEntityRepository
        extends JpaRepository<SecurityCheckPersistenceEntity, Long> {
}
