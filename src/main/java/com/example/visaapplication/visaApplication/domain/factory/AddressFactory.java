package com.example.visaapplication.visaApplication.domain.factory;

import com.example.visaapplication.visaApplication.domain.model.Address;
import com.example.visaapplication.visaApplication.infrastructure.persistence.entity.AddressPersistenceEntity;

public class AddressFactory {
    public static Address mapToAddress(AddressPersistenceEntity entity) {
        return new Address(
                entity.getId(), entity.getCountry(), entity.getCity(), entity.getPostCode(),
                entity.getAddress(), entity.getPhoneNumber()
        );
    }
}
