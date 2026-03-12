package com.example.visaapplication.visaApplication.domain.model;

import com.example.visaapplication.common.exception.DomainException;
import lombok.Getter;
import lombok.experimental.Accessors;

import java.time.Instant;
import java.util.Date;

@Accessors(fluent = true)
@Getter
public class Passport {
    private final PassportNumber number;
    private final Date expirationDate;
    private final String country;

    public Passport(
            PassportNumber number, Date expirationDate, String country
    ) throws DomainException {
        if (expirationDate.after(Date.from(Instant.now()))) {
            throw new DomainException(
                    String.format("Passport with number %s has expired", number.value())
            );
        }

        this.number = number;
        this.expirationDate = expirationDate;
        this.country = country;
    }
}
