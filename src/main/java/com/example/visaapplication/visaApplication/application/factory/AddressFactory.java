package com.example.visaapplication.visaApplication.application.factory;

import com.example.visaapplication.visaApplication.domain.model.Address;
import com.example.visaapplication.visaApplication.infrastructure.entity.AddressEntity;

public class AddressFactory {
    public static Address mapToAddress(AddressEntity entity) {
        return new Address(
                entity.getId(), entity.getCountry(), entity.getCity(), entity.getPostCode(),
                entity.getAddress(), entity.getPhoneNumber()
        );
    }
}
