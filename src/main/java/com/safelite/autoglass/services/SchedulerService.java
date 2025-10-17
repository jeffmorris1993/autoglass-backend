package com.safelite.autoglass.services;
import com.safelite.autoglass.dto.CheckoutDTO.*;

public interface SchedulerService {
    HoldSlotResponse hold(HoldSlotRequest req);
    OrderConfirmResponse confirm(OrderConfirmRequest req);
}
