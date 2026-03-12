package com.example.visaapplication.visaApplication.application.service;

import com.example.visaapplication.common.exception.DomainException;
import com.example.visaapplication.visaApplication.application.dto.VisaApplicationDTO;
import com.example.visaapplication.visaApplication.application.factory.ApplicantFactory;
import com.example.visaapplication.visaApplication.application.factory.PassportFactory;
import com.example.visaapplication.visaApplication.application.factory.VisaApplicationFactory;
import com.example.visaapplication.visaApplication.application.factory.VisaFeeReceiptFactory;
import com.example.visaapplication.visaApplication.domain.model.Applicant;
import com.example.visaapplication.visaApplication.domain.model.Passport;
import com.example.visaapplication.visaApplication.domain.model.VisaApplication;
import com.example.visaapplication.visaApplication.domain.model.VisaFeeReceipt;
import com.example.visaapplication.visaApplication.infrastructure.entity.ApplicantEntity;
import com.example.visaapplication.visaApplication.infrastructure.entity.PassportEntity;
import com.example.visaapplication.visaApplication.infrastructure.entity.PaymentEntity;
import com.example.visaapplication.visaApplication.infrastructure.entity.VisaApplicationEntity;
import com.example.visaapplication.visaApplication.infrastructure.mapper.VisaApplicationEntityMapper;
import com.example.visaapplication.visaApplication.infrastructure.repository.ApplicantEntityRepository;
import com.example.visaapplication.visaApplication.infrastructure.repository.PassportEntityRepository;
import com.example.visaapplication.visaApplication.infrastructure.repository.PaymentEntityRepository;
import com.example.visaapplication.visaApplication.infrastructure.repository.VisaApplicationEntityRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class VisaApplicationService {
    private final ApplicationEventPublisher applicationEventPublisher;

    private final VisaApplicationEntityRepository visaApplicationEntityRepository;
    private final ApplicantEntityRepository applicantEntityRepository;
    private final PassportEntityRepository passportEntityRepository;
    private final PaymentEntityRepository paymentEntityRepository;

    @Transactional
    public void processVisaApplication(VisaApplicationDTO visaApplicationDTO)
            throws DomainException {
        ApplicantEntity applicantEntity =
                applicantEntityRepository.findById(visaApplicationDTO.applicantId())
                        .orElseThrow(() -> new DomainException(
                                String.format("Applicant with id %s doesn't exist",
                                        visaApplicationDTO.applicantId())
                        ));
        Applicant applicant = ApplicantFactory.mapToApplicant(applicantEntity);

        PassportEntity passportEntity =
                passportEntityRepository.findByNumber(visaApplicationDTO.passportNumber())
                        .orElseThrow(() -> new DomainException(
                                String.format("Passport with number %s doesn't exist",
                                        visaApplicationDTO.passportNumber())
                        ));
        Passport passport = PassportFactory.mapToPassport(passportEntity);

        PaymentEntity paymentEntity =
                paymentEntityRepository.findById(visaApplicationDTO.feeReceiptId())
                        .orElseThrow(() -> new DomainException(
                                String.format("Payment with id %s doesn't exist",
                                        visaApplicationDTO.feeReceiptId())
                        ));
        VisaFeeReceipt visaFeeReceipt = VisaFeeReceiptFactory.mapToVisaFeeReceipt(paymentEntity);

        VisaApplication visaApplication = VisaApplicationFactory.createVisaApplication(
                applicant, passport, LocalDate.now(), visaApplicationDTO.purposeOfVisit(),
                visaApplicationDTO.intendedArrivalDate(), visaFeeReceipt,
                visaApplicationDTO.countryCode()
        );

        visaApplication.checkIfValidForSubmission();
        visaApplication.submit();
        VisaApplicationEntity visaApplicationEntity =
                VisaApplicationEntityMapper.mapToVisaApplicationEntity(visaApplication);
        visaApplicationEntityRepository.save(visaApplicationEntity);

        visaApplication.getDomainEvents().forEach(applicationEventPublisher::publishEvent);
        visaApplication.clearDomainEvents();
    }
}
