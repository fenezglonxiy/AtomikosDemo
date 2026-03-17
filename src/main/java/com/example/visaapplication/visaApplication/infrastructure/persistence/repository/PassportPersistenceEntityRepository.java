package com.example.visaapplication.visaApplication.infrastructure.persistence.repository;

import com.example.visaapplication.visaApplication.infrastructure.persistence.entity.PassportPersistenceEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PassportPersistenceEntityRepository extends JpaRepository<PassportPersistenceEntity, Long> {
    Optional<PassportPersistenceEntity> findByNumber(String number);
}
