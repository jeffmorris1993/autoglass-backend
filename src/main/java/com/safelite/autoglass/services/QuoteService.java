package com.safelite.autoglass.services;
import com.safelite.autoglass.dto.QuotesDTO.*;

public interface QuoteService {
    ListResponse getOffers(ListRequest req);
}

