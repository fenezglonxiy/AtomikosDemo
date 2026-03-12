package com.example.visaapplication.visaApplication.infrastructure.repository;

import com.example.visaapplication.visaApplication.infrastructure.entity.AddressEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AddressEntityRepository extends JpaRepository<AddressEntity, Long> {
}
