package com.example.visaapplication.visaApplication.infrastructure.persistence.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Entity
@Table(name = "`PAYMENT`")
@NoArgsConstructor
@AllArgsConstructor
@Getter
public class PaymentPersistenceEntity {
    @Id
    @GeneratedValue
    private Long id;

    @Column(name = "charged_amount")
    private BigDecimal chargedAmount;

    private boolean valid;
}
