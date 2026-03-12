package com.example.visaapplication.visaApplication.application.controller;

import com.example.visaapplication.common.exception.DomainException;
import com.example.visaapplication.visaApplication.application.dto.VisaApplicationDTO;
import com.example.visaapplication.visaApplication.application.service.VisaApplicationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/visa")
@RequiredArgsConstructor
public class VisaApplicationController {
    private final VisaApplicationService visaApplicationService;

    @PostMapping("/apply")
    @ResponseStatus(HttpStatus.CREATED)
    public void apply(@RequestBody VisaApplicationDTO visaApplicationDTO) throws DomainException {
        visaApplicationService.processVisaApplication(visaApplicationDTO);
    }
}
