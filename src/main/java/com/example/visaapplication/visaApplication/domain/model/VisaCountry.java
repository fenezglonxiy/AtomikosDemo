package com.example.visaapplication.visaApplication.domain.model;

import com.example.visaapplication.common.exception.DomainException;
import lombok.Getter;

@Getter
public enum VisaCountry {
    NOVARVIA("NVR"),
    ZEPHYRIA("ZPH"),
    ELDORIA("ELD"),
    LUMINEA("LUM"),
    ARCTURON("ARC"),
    SYLVANTERRA("SYL"),
    CELESTION("CLS"),
    VALERION("VLR"),
    IGNATIA("IGN"),
    AQUATERRA("AQT");

    private final String code;

    VisaCountry(String code) {
        this.code = code;
    }

    public static VisaCountry getCountryByCode(String code) throws DomainException {
        for (VisaCountry country : VisaCountry.values()) {
            if (country.code.equalsIgnoreCase(code)) {
                return country;
            }
        }

        throw new DomainException(String.format("Country with code %s does not exist", code));
    }
}
