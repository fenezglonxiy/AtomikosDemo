package com.example.visaapplication.visaApplication.infrastructure.mapper;

import com.example.visaapplication.visaApplication.domain.model.Address;
import com.example.visaapplication.visaApplication.infrastructure.entity.AddressEntity;

public class AddressEntityMapper {
    public static AddressEntity mapToAddressEntity(Address address) {
        return new AddressEntity(
                address.id(), address.country(), address.city(), address.postCode(),
                address.address(), address.phoneNumber()
        );
    }
}
