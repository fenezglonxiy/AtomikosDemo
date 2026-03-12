package com.example.visaapplication.visaApplication.infrastructure.repository;

import com.example.visaapplication.visaApplication.infrastructure.entity.PassportEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PassportEntityRepository extends JpaRepository<PassportEntity, Long> {
    Optional<PassportEntity> findByNumber(String number);
}
