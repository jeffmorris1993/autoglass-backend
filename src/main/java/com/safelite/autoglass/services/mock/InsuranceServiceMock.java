package com.safelite.autoglass.services.mock;

import com.safelite.autoglass.dto.InsuranceDTO.*;
import com.safelite.autoglass.services.InsuranceService;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service @Profile({"mock","prod"})
public class InsuranceServiceMock implements InsuranceService {
    @Override
    public CheckResponse check(CheckRequest req) {
        if (req.provider() != null && req.provider().equalsIgnoreCase("GEICO")) {
            return new CheckResponse("full", new BigDecimal("9999"), BigDecimal.ZERO, List.of("Glass fully covered"));
        }
        return new CheckResponse("partial", new BigDecimal("150"), new BigDecimal("70"), List.of("$150 glass benefit"));
    }
}
