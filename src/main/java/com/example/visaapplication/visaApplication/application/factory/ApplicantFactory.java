package com.example.visaapplication.visaApplication.application.factory;

import com.example.visaapplication.visaApplication.domain.model.Address;
import com.example.visaapplication.visaApplication.domain.model.Applicant;
import com.example.visaapplication.visaApplication.domain.model.ApplicantId;
import com.example.visaapplication.visaApplication.infrastructure.entity.ApplicantEntity;

public class ApplicantFactory {
    public static Applicant mapToApplicant(ApplicantEntity entity) {
        Address address = AddressFactory.mapToAddress(entity.getAddress());

        return new Applicant(
                mapToApplicantId(entity.getId()), entity.getFullName(), entity.getDateOfBirth(),
                address, entity.getNationality()
        );
    }

    public static ApplicantId mapToApplicantId(Long id) {
        return new ApplicantId(id);
    }
}
