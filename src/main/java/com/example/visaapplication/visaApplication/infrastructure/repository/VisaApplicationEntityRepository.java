package com.example.visaapplication.visaApplication.infrastructure.repository;

import com.example.visaapplication.visaApplication.infrastructure.entity.VisaApplicationEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VisaApplicationEntityRepository
        extends JpaRepository<VisaApplicationEntity, Long> {
}
