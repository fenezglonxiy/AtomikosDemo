package com.example.visaapplication.visaApplication.infrastructure.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "`VISA_APPLICATION`")
@NoArgsConstructor
@AllArgsConstructor
@Getter
public class VisaApplicationEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @JoinColumn(name = "applicant_id", nullable = false)
    @OneToOne(fetch = FetchType.LAZY)
    private ApplicantEntity applicant;

    @JoinColumn(name = "passport_number", nullable = false)
    @OneToOne(fetch = FetchType.LAZY)
    private PassportEntity passport;

    @Column(name = "application_date")
    private LocalDate applicationDate;

    @Column(name = "intended_arrival_date")
    private LocalDate intendedArrivalDate;

    private String type;

    private String status;

    private String country;

    @JoinColumn(name = "payment_id", nullable = false)
    @OneToOne(fetch = FetchType.LAZY)
    private PaymentEntity feeReceipt;
}
