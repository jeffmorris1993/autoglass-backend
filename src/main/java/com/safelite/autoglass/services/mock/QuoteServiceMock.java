package com.safelite.autoglass.services.mock;

import com.safelite.autoglass.dto.CommonDTO.*;
import com.safelite.autoglass.dto.QuotesDTO.*;
import com.safelite.autoglass.services.QuoteService;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

@Service @Profile({"mock","prod"})
public class QuoteServiceMock implements QuoteService {
    @Override
    public ListResponse getOffers(ListRequest r) {
        Offer mobile = new Offer(
                "offr_123","mobile",
                new TimeWindow(Instant.now().plusSeconds(86400+3600), Instant.now().plusSeconds(86400+3*3600)),
                null, new BigDecimal("220.00"),
                List.of(new LineItem("labor", new BigDecimal("180.00")), new LineItem("mobile_fee", new BigDecimal("40.00"))),
                "USD", null
        );
        Offer inShop = new Offer(
                "offr_124","in_shop",
                new TimeWindow(Instant.now().plusSeconds(86400+10*3600), Instant.now().plusSeconds(86400+10*3600+1800)),
                new Shop("Local Center","123 Main St",2.4),
                new BigDecimal("200.00"),
                List.of(new LineItem("labor", new BigDecimal("200.00"))),
                "USD", 2.4
        );
        return new ListResponse(List.of(mobile, inShop));
    }
}
