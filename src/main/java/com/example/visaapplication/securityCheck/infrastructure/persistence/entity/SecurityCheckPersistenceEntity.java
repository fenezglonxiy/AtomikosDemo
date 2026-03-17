package com.example.visaapplication.securityCheck.infrastructure.persistence.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "SECURITY_CHECK")
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
public class SecurityCheckPersistenceEntity {
    @Id
    private Long id;

    private long visaApplicationId;

    private long passportId;
}
