package com.example.visaapplication.visaApplication.infrastructure.persistence.repository;

import com.example.visaapplication.visaApplication.infrastructure.persistence.entity.PaymentPersistenceEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PaymentPersistenceEntityRepository extends JpaRepository<PaymentPersistenceEntity, Long> {
}
