package com.example.visaapplication.visaApplication.infrastructure.persistence.mapper;

import com.example.visaapplication.visaApplication.domain.model.Address;
import com.example.visaapplication.visaApplication.infrastructure.persistence.entity.AddressPersistenceEntity;

public class AddressPersistenceEntityMapper {
    public static AddressPersistenceEntity mapToAddressEntity(Address address) {
        return new AddressPersistenceEntity(
                address.id(), address.country(), address.city(), address.postCode(),
                address.address(), address.phoneNumber()
        );
    }
}
