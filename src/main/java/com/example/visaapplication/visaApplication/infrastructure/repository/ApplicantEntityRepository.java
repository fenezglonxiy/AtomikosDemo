package com.example.visaapplication.visaApplication.infrastructure.repository;

import com.example.visaapplication.visaApplication.infrastructure.entity.ApplicantEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ApplicantEntityRepository extends JpaRepository<ApplicantEntity, Long> {
}
