package com.example.visaapplication.securityCheck.application.service;

import com.example.visaapplication.common.exception.DomainException;
import com.example.visaapplication.securityCheck.application.producer.VisCheckProducer;
import com.example.visaapplication.securityCheck.application.storage.SecurityCheckStorage;
import com.example.visaapplication.securityCheck.domain.factory.SecurityCheckFactory;
import com.example.visaapplication.securityCheck.domain.model.SecurityCheck;
import com.example.visaapplication.securityCheck.infrastructure.messaging.message.RequireVisCheckResultMessage;
import com.example.visaapplication.securityCheck.infrastructure.messaging.message.VisaApplicationCheckRequiredMessage;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@AllArgsConstructor
public class SecurityCheckService {
    private final SecurityCheckStorage securityCheckStorage;

    private final VisCheckProducer visCheckProducer;

    @Transactional
    public void processVisaApplicationSecurityCheck(
            VisaApplicationCheckRequiredMessage message
    ) {
        // Fetch the database containing security check records to determine whether the passport
        // and visa application are already checked.
        // If true, send a message containing the security check result to the responseDestination.
        // Otherwise, fetch passport using passportId in VisaApplicationCheckRequiredMessage
        // ...
        // Perform security check on passport
        // ...
        // If the passport is valid, determine the vis (Visa Information System or something else)
        // of the country with the countryCode in VisaApplicationCheckRequiredMessage and send a
        // RequireVisCheckMessage to the vis.
        SecurityCheck securityCheck =
                SecurityCheckFactory.createSecurityCheck(
                        message.visaApplicationId(),
                        message.passportId()
                );
        securityCheckStorage.save(securityCheck);
        visCheckProducer.produceRequireVisCheckMessage(securityCheck);
    }

    @Transactional
    public void updateVisCheckResult(
        RequireVisCheckResultMessage message
    ) throws DomainException {
        SecurityCheck securityCheck = securityCheckStorage.findById(message.securityCheckId());
        securityCheck.updateVisCheckResult();
        securityCheckStorage.save(securityCheck);   
    }
}
