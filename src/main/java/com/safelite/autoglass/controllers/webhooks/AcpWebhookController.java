package com.safelite.autoglass.controllers.webhooks;

import com.safelite.autoglass.repos.EventLogRepo;
import com.safelite.autoglass.repos.entities.EventLogEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/webhooks")
@RequiredArgsConstructor
public class AcpWebhookController {
    private final EventLogRepo events;

    @PostMapping("/acp")
    public void acp(@RequestBody String payload, @RequestHeader Map<String,String> headers) {
        EventLogEntity e = new EventLogEntity();
        e.setType("ACP_WEBHOOK_RECEIVED");
        e.setSubjectId(headers.getOrDefault("x-acp-event-id", "unknown"));
        e.setPayloadJson(payload);
        e.setCreatedAt(OffsetDateTime.now(ZoneOffset.UTC).toLocalDateTime());
        events.save(e);
    }
}
