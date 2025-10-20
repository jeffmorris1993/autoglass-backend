package com.safelite.autoglass.controllers;

import com.safelite.autoglass.app.OffersAppService;
import com.safelite.autoglass.dto.QuotesDTO.*;
import com.safelite.autoglass.services.QuoteService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class QuotesController {
    private final QuoteService quotes;
    private final OffersAppService offersApp;

    @GetMapping("/quotes")
    public ListResponse list(@RequestParam String sessionId) {
        ListResponse resp = quotes.getOffers(new ListRequest(sessionId, null, null, null, null, null));
        // Persist what we showed so holds/ACP can reference it
        offersApp.persist(sessionId, resp.offers());
        return resp;
    }
}
