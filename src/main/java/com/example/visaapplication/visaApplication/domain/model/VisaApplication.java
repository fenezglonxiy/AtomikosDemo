package com.example.visaapplication.visaApplication.domain.model;

import com.example.visaapplication.common.AggregateRoot;
import com.example.visaapplication.common.exception.DomainException;
import com.example.visaapplication.visaApplication.domain.event.SecurityCheckRequiredEvent;
import lombok.Getter;
import lombok.experimental.Accessors;

@Accessors(fluent = true)
@Getter
public class VisaApplication extends AggregateRoot<VisaApplicationId> {
    private final Applicant applicant;
    private final Passport passport;
    private final VisaApplicationDate applicationDate;
    private final VisaArrivalDate intendedArrivalDate;
    private final VisaType type;
    private VisaApplicationStatus status;
    private final VisaFeeReceipt feeReceipt;
    private final VisaCountry country;

    public VisaApplication(VisaApplicationId id, Applicant applicant, Passport passport,
                           VisaApplicationDate applicationDate, String purposeOfVisit,
                           VisaArrivalDate intendedArrivalDate, VisaFeeReceipt feeReceipt,
                           String countryCode) throws DomainException {
        super(id);
        VisaCountry country = VisaCountry.getCountryByCode(countryCode);
        VisaType type = VisaType.getTypeByPurposeOfVisit(purposeOfVisit);
        feeReceipt.checkIfValid();
        intendedArrivalDate.checkIfWithinAcceptanceRangeAfterApplicationDate(
                applicationDate, country
        );
        this.applicant = applicant;
        this.passport = passport;
        this.applicationDate = applicationDate;
        this.type = type;
        this.intendedArrivalDate = intendedArrivalDate;
        this.status = VisaApplicationStatus.UNSUBMITTED;
        this.feeReceipt = feeReceipt;
        this.country = country;
    }

    public void checkIfValidForSubmission() throws DomainException {
        feeReceipt.checkIfValid();
        intendedArrivalDate.checkIfWithinAcceptanceRangeAfterApplicationDate(
                applicationDate, country
        );
    }

    public void submit() {
        status = VisaApplicationStatus.SUBMITTED;
        registerDomainEvent(new SecurityCheckRequiredEvent(this, this));
    }
}
