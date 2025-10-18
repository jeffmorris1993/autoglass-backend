package com.safelite.autoglass.controllers;

import com.safelite.autoglass.dto.InsuranceDTO.*;
import com.safelite.autoglass.services.InsuranceService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class InsuranceController {
    private final InsuranceService insurance;

    @PostMapping("/insurance/check")
    public CheckResponse check(@Valid @RequestBody CheckRequest req) {
        return insurance.check(req);
    }
}
