package com.example.visaapplication.visaApplication.infrastructure.persistence.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.Date;

@Entity
@Table(name = "`PASSPORT`")
@NoArgsConstructor
@AllArgsConstructor
@Getter
public class PassportPersistenceEntity {
    @Id
    private String number;

    @Column(name = "expiration_date")
    private Date expirationDate;

    private String country;
}
