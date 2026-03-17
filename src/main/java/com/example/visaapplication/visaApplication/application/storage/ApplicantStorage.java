package com.example.visaapplication.visaApplication.application.storage;

import com.example.visaapplication.common.exception.DomainException;
import com.example.visaapplication.visaApplication.domain.factory.ApplicantFactory;
import com.example.visaapplication.visaApplication.domain.model.Applicant;
import com.example.visaapplication.visaApplication.infrastructure.persistence.entity.ApplicantPersistenceEntity;
import com.example.visaapplication.visaApplication.infrastructure.persistence.repository.ApplicantPersistenceEntityRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ApplicantStorage {
    private final ApplicantPersistenceEntityRepository applicantPersistenceEntityRepository;

    public Applicant findById(long applicantId) throws DomainException {
        ApplicantPersistenceEntity applicantPersistenceEntity =
                applicantPersistenceEntityRepository.findById(applicantId)
                        .orElseThrow(() -> new DomainException(
                                String.format(
                                        "Applicant with id %s doesn't exist",
                                        applicantId
                                )
                        ));
        return ApplicantFactory.mapToApplicant(applicantPersistenceEntity);
    }
}
