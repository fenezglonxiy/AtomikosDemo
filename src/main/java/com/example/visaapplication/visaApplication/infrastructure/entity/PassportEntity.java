package com.example.visaapplication.visaApplication.infrastructure.entity;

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
public class PassportEntity {
    @Id
    private String number;

    @Column(name = "expiration_date")
    private Date expirationDate;

    private String country;
}
