package com.example.visaapplication.visaApplication.domain.model;

import com.example.visaapplication.common.ID;
import com.example.visaapplication.common.exception.DomainException;
import lombok.Getter;
import lombok.experimental.Accessors;

@Accessors(fluent = true)
@Getter
public class PassportNumber implements ID<String> {
    public final String value;

    public PassportNumber(String value) throws DomainException {
        checkIfFormatValid(value);
        this.value = value;
    }

    private static void checkIfFormatValid(String value) throws DomainException {
        if (value.length() != 6) {
            throw new DomainException("Length of passport number is not valid");
        }

        if (!value.substring(0, 3).matches("^[A-Z]+$") ||
                !value.substring(3).matches("^[0-9]+$")) {
            throw new DomainException("Format of passport number is not valid");
        }
    }
}
