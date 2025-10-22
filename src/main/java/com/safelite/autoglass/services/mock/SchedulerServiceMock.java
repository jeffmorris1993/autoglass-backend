package com.safelite.autoglass.services.mock;

import com.safelite.autoglass.dto.CheckoutDTO.*;
import com.safelite.autoglass.dto.CommonDTO.*;
import com.safelite.autoglass.services.SchedulerService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.UUID;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Slf4j
@Service @Profile({"mock","prod"})
public class SchedulerServiceMock implements SchedulerService {

    private static final Logger logger = (Logger) LoggerFactory.getLogger(SchedulerServiceMock.class);

    /** TODO: Pricing snapshot needs to be generated based on the selected offer in the HoldSlotRequest */
    @Override
    public HoldSlotResponse hold(HoldSlotRequest req) {
        logger.info("Holding slot for offerId={} for session={}", req.offerId(), req.sessionId());
        PricingSnapshot snap = new PricingSnapshot(
                new BigDecimal("220.00"), new BigDecimal("0.00"), new BigDecimal("220.00"),
                List.of(new LineItem("labor", new BigDecimal("180.00")), new LineItem("mobile_fee", new BigDecimal("40.00")))
        );
        return new HoldSlotResponse("hold_" + UUID.randomUUID(), Instant.now().plusSeconds(600), snap);
    }

    @Override
    public OrderConfirmResponse confirm(OrderConfirmRequest req) {
        Technician tech = new Technician("Alex","+1-555-111-2222");
        TimeWindow win = new TimeWindow(Instant.now().plusSeconds(86400+3600), Instant.now().plusSeconds(86400+3*3600));
        return new OrderConfirmResponse("ord_" + UUID.randomUUID(), tech, win, List.of("sms","email"));
    }
}
