package com.example.visaapplication.securityCheck.domain.model;

import com.example.visaapplication.common.AggregateRoot;
import lombok.Getter;

@Getter
public class SecurityCheck extends AggregateRoot<SecurityCheckId> {
    private final long visaApplicationId;
    private final long passportId;
    private boolean isValid;

    public SecurityCheck(
            SecurityCheckId id,
            long visaApplicationId,
            long passportId
    ) {
        super(id);
        this.visaApplicationId = visaApplicationId;
        this.passportId = passportId;
        this.isValid = false;
    }

    public void updateVisCheckResult() {
        isValid = true;
    }
}
