package com.safelite.autoglass.controllers;

import com.safelite.autoglass.dto.CheckoutDTO.*;
import com.safelite.autoglass.services.SchedulerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class CheckoutController {
    private final SchedulerService sched;

    @PostMapping("/slots/hold")
    public HoldSlotResponse hold(@RequestBody HoldSlotRequest req) {
        return sched.hold(req);
    }

    @PostMapping("/order/confirm")
    public OrderConfirmResponse confirm(@Valid @RequestBody OrderConfirmRequest req) {
        return sched.confirm(req);
    }
}
