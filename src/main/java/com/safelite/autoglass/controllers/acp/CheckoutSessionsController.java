package com.safelite.autoglass.controllers.acp;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.safelite.autoglass.domain.HoldStatus;
import com.safelite.autoglass.domain.OrderStatus;
import com.safelite.autoglass.domain.PaymentStatus;
import com.safelite.autoglass.dto.CommonDTO.PricingSnapshot;
import com.safelite.autoglass.dto.CommonDTO.Technician;
import com.safelite.autoglass.dto.acp2.CheckoutSessionDTO.*;
import com.safelite.autoglass.dto.CheckoutDTO.HoldSlotRequest;
import com.safelite.autoglass.dto.CheckoutDTO.HoldSlotResponse;
import com.safelite.autoglass.dto.CheckoutDTO.OrderConfirmRequest;
import com.safelite.autoglass.dto.CheckoutDTO.OrderConfirmResponse;
import com.safelite.autoglass.repos.*;
import com.safelite.autoglass.repos.entities.*;
import com.safelite.autoglass.services.SchedulerService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/checkout/sessions")
@RequiredArgsConstructor
public class CheckoutSessionsController {

    private final SchedulerService scheduler;
    private final HoldRepo holds;
    private final OrderRepo orders;
    private final PaymentRepo payments;
    private final EventLogRepo events;
    private final ObjectMapper om;

    @PostMapping
    @Transactional
    public CheckoutSession create(@RequestBody CreateRequest req) {
        HoldSlotResponse hold = scheduler.hold(new HoldSlotRequest(req.session_id(), req.offer_id()));

        HoldEntity he = new HoldEntity();
        he.setId(hold.holdId());
        he.setSessionId(req.session_id());
        he.setOfferId(req.offer_id());
        he.setExpiresAt(OffsetDateTime.ofInstant(hold.expiresAt(), ZoneOffset.UTC).toLocalDateTime());
        he.setStatus(HoldStatus.ACTIVE);
        he.setSummaryJson(writeJson(hold.summary()));
        holds.save(he);

        appendEvent("ACP_SESSION_CREATED", he.getId(), hold);

        return toSessionView(he);
    }

    @GetMapping("/{id}")
    public CheckoutSession get(@PathVariable String id) {
        HoldEntity he = holds.findById(id).orElseThrow();
        return toSessionView(he);
    }

    @PostMapping("/{id}/confirm")
    @Transactional
    public ConfirmResponse confirm(@PathVariable String id, @RequestBody ConfirmRequest req) {
        HoldEntity he = holds.findById(id).orElseThrow();

        var existing = orders.findByHoldId(id);
        if (existing.isPresent()) {
            return new ConfirmResponse(id, "succeeded");
        }

        PricingSnapshot snap = read(he.getSummaryJson(), PricingSnapshot.class);
        BigDecimal amountDue = snap.customerOwed();

        PaymentEntity pe = new PaymentEntity();
        pe.setId(req.payment_intent_id() != null ? req.payment_intent_id() : ("pi_dev_" + UUID.randomUUID()));
        pe.setAmount(amountDue);
        pe.setCurrency("USD");
        pe.setStatus(PaymentStatus.succeeded); // mocked: succeed immediately
        pe.setUpdatedAt(OffsetDateTime.now(ZoneOffset.UTC).toLocalDateTime());
        payments.save(pe);

        OrderConfirmResponse conf = scheduler.confirm(new OrderConfirmRequest(he.getSessionId(), he.getId(), "succeeded", pe.getId()));

        OrderEntity oe = new OrderEntity();
        oe.setId(conf.orderId());
        oe.setSessionId(he.getSessionId());
        oe.setHoldId(he.getId());
        oe.setFinalPrice(amountDue);
        oe.setWindowStart(OffsetDateTime.ofInstant(conf.window().start(), ZoneOffset.UTC).toLocalDateTime());
        oe.setWindowEnd(OffsetDateTime.ofInstant(conf.window().end(), ZoneOffset.UTC).toLocalDateTime());
        oe.setTechJson(writeJson(conf.technician()));
        oe.setStatus(OrderStatus.BOOKED);
        oe.setCreatedAt(OffsetDateTime.now(ZoneOffset.UTC).toLocalDateTime());
        orders.save(oe);

        pe.setOrderId(oe.getId());
        payments.save(pe);

        he.setStatus(HoldStatus.CONFIRMED);
        holds.save(he);

        appendEvent("ACP_SESSION_CONFIRMED", id, conf);

        return new ConfirmResponse(id, "succeeded");
    }

    private CheckoutSession toSessionView(HoldEntity he) {
        PricingSnapshot snap = read(he.getSummaryJson(), PricingSnapshot.class);

        long subtotalCents = toCents(snap.subtotal());
        long coveredCents  = toCents(snap.covered());
        long dueCents      = toCents(snap.customerOwed());

        List<LineItem> items = snap.items().stream()
                .map(li -> {
                    long amt = toCents(li.amount());
                    return new LineItem("li_" + li.code(), li.code(), 1, amt, 0L, amt, 0L, amt);
                })
                .toList();

        var fulfillment = List.of(
                new FulfillmentOption("service", he.getOfferId(),
                        "Scheduled Mobile Service", "Technician will come to your location",
                        dueCents, 0L, dueCents, null, null)
        );

        var totals = List.of(
                new Total("subtotal", "Subtotal", subtotalCents),
                new Total("coverage", "Insurance Coverage", -coveredCents),
                new Total("total", "Total", dueCents)
        );

        var provider = new PaymentProvider("stripe", List.of("card"));
        String status = orders.findByHoldId(he.getId()).isPresent() ? "succeeded" : "ready_for_payment";

        return new CheckoutSession(
                he.getId(),
                status,
                "usd",
                null,
                provider,
                items,
                fulfillment,
                he.getOfferId(),
                totals,
                List.of(),
                List.of(),
                he.getExpiresAt().toInstant(ZoneOffset.UTC)
        );
    }

    private long toCents(BigDecimal dollars) {
        if (dollars == null) return 0L;
        return dollars.movePointRight(2).setScale(0).longValueExact();
    }

    private void appendEvent(String type, String subjectId, Object payload) {
        EventLogEntity e = new EventLogEntity();
        e.setType(type);
        e.setSubjectId(subjectId);
        e.setPayloadJson(writeJson(payload));
        e.setCreatedAt(OffsetDateTime.now(ZoneOffset.UTC).toLocalDateTime());
        events.save(e);
    }

    private String writeJson(Object o) {
        try { return om.writeValueAsString(o); }
        catch (Exception e) { throw new RuntimeException(e); }
    }
    private <T> T read(String json, Class<T> type) {
        try { return om.readValue(json, type); }
        catch (Exception e) { throw new RuntimeException(e); }
    }
}