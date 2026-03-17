package com.example.visaapplication.visaApplication.application.service;

import com.example.visaapplication.common.exception.DomainException;
import com.example.visaapplication.visaApplication.application.dto.VisaApplicationDTO;
import com.example.visaapplication.visaApplication.application.producer.SecurityCheckProducer;
import com.example.visaapplication.visaApplication.application.storage.ApplicantStorage;
import com.example.visaapplication.visaApplication.application.storage.PassportStorage;
import com.example.visaapplication.visaApplication.application.storage.VisaApplicationStorage;
import com.example.visaapplication.visaApplication.application.storage.VisaFeeReceiptStorage;
import com.example.visaapplication.visaApplication.domain.factory.VisaApplicationFactory;
import com.example.visaapplication.visaApplication.domain.model.Applicant;
import com.example.visaapplication.visaApplication.domain.model.Passport;
import com.example.visaapplication.visaApplication.domain.model.VisaApplication;
import com.example.visaapplication.visaApplication.domain.model.VisaFeeReceipt;
import com.example.visaapplication.visaApplication.infrastructure.persistence.entity.VisaApplicationPersistenceEntity;
import com.example.visaapplication.visaApplication.infrastructure.persistence.repository.VisaApplicationPersistenceEntityRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class VisaApplicationService {
    private final SecurityCheckProducer securityCheckProducer;

    private final ApplicantStorage applicantStorage;
    private final PassportStorage passportStorage;
    private final VisaFeeReceiptStorage visaFeeReceiptStorage;
    private final VisaApplicationStorage visaApplicationStorage;

    @Transactional
    public void processVisaApplication(VisaApplicationDTO visaApplicationDTO)
            throws DomainException {
        Applicant applicant = applicantStorage.findById(visaApplicationDTO.applicantId());
        Passport passport = passportStorage.findByNumber(visaApplicationDTO.passportNumber());
        VisaFeeReceipt visaFeeReceipt = visaFeeReceiptStorage.findById(
                visaApplicationDTO.feeReceiptId()
        );

        VisaApplication visaApplication = VisaApplicationFactory.createVisaApplication(
                applicant, passport, LocalDate.now(), visaApplicationDTO.purposeOfVisit(),
                visaApplicationDTO.intendedArrivalDate(), visaFeeReceipt,
                visaApplicationDTO.countryCode()
        );

        VisaApplicationPersistenceEntity visaApplicationPersistenceEntity =
                visaApplicationStorage.save(visaApplication);
        visaApplication.checkIfValidForSubmission();
        visaApplication.submit();
        securityCheckProducer.produceSecurityCheckRequiredEvent(
                visaApplicationPersistenceEntity.getId(),
                visaApplication.country().getCode()
        );
    }
}
