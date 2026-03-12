package com.example.visaapplication.visaApplication.infrastructure.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "`ADDRESS`")
@NoArgsConstructor
@AllArgsConstructor
@Getter
public class AddressEntity {
    @Id
    @GeneratedValue
    private Long id;

    private String country;

    private String city;

    @Column(name = "post_code")
    private String postCode;

    private String address;

    @Column(name = "phone_number")
    private String phoneNumber;
}
