package com.safelite.autoglass.controllers;

import com.safelite.autoglass.dto.QuotesDTO.*;
import com.safelite.autoglass.services.QuoteService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class QuotesController {
    private final QuoteService quotes;

    @GetMapping("/quotes")
    public ListResponse list(@RequestParam String sessionId) {
        return quotes.getOffers(new ListRequest(sessionId, null, null, null, null, null));
    }
}
