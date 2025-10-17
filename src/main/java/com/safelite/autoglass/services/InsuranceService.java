package com.safelite.autoglass.services;
import com.safelite.autoglass.dto.InsuranceDTO.*;

public interface InsuranceService {
    CheckResponse check(CheckRequest req);
}
