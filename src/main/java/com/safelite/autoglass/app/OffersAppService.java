package com.safelite.autoglass.app;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.safelite.autoglass.dto.QuotesDTO.Offer;
import com.safelite.autoglass.repos.OfferRepo;
import com.safelite.autoglass.repos.entities.OfferEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OffersAppService {

    private final OfferRepo offers;
    private final ObjectMapper om;

    /** Persist (or upsert) all offers returned for a session. */
    public void persist(String sessionId, List<Offer> list) {
        OffsetDateTime now = OffsetDateTime.now();
        for (Offer o : list) {
            OfferEntity e = new OfferEntity();
            e.setId(o.offerId());
            e.setSessionId(sessionId);
            try {
                e.setSnapshotJson(om.writeValueAsString(o));
            } catch (Exception ex) {
                throw new RuntimeException("Failed to serialize offer " + o.offerId(), ex);
            }
            e.setCreatedAt(now.toLocalDateTime());
            offers.save(e); // upsert by primary key
        }
    }
}
