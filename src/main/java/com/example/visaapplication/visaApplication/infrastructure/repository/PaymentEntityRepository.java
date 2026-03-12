package com.example.visaapplication.visaApplication.infrastructure.repository;

import com.example.visaapplication.visaApplication.infrastructure.entity.PaymentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PaymentEntityRepository extends JpaRepository<PaymentEntity, Long> {
}
