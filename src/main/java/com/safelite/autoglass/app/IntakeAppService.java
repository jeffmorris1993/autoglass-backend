package com.safelite.autoglass.app;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.safelite.autoglass.domain.SessionState;
import com.safelite.autoglass.dto.CommonDTO.Vehicle;
import com.safelite.autoglass.dto.IntakeDTO.*;
import com.safelite.autoglass.dto.UploadsDTO;
import com.safelite.autoglass.repos.IntakeRepo;
import com.safelite.autoglass.repos.SessionRepo;
import com.safelite.autoglass.repos.entities.IntakeEntity;
import com.safelite.autoglass.repos.entities.SessionEntity;
import com.safelite.autoglass.services.UploadsService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class IntakeAppService {
    private final SessionRepo sessions;
    private final IntakeRepo intakes;
    private final UploadsService uploads;
    private final ObjectMapper om = new ObjectMapper();

    public CreateResponse create(CreateRequest req) {
        String sessionId = UUID.randomUUID().toString();
        SessionEntity s = new SessionEntity();
        s.setId(sessionId);
        s.setCurrentState(SessionState.COLLECTING_DETAILS);
        s.setCreatedAt(OffsetDateTime.now().toLocalDateTime());
        s.setUpdatedAt(OffsetDateTime.now().toLocalDateTime());
        sessions.save(s);

        Map<String,String> missing = new LinkedHashMap<>();
        missing.put("zip","required");
        missing.put("vehicle","required");
        missing.put("glassPosition","required");

        String presigned = uploads.presign(new UploadsDTO.PresignUploadRequest(sessionId,"DAMAGE")).url();
        return new CreateResponse(sessionId, missing, presigned);
    }

    public CreateResponse update(String sessionId, UpdateRequest req) {
        SessionEntity s = sessions.findById(sessionId).orElseThrow();
        s.setUpdatedAt(OffsetDateTime.now().toLocalDateTime());
        sessions.save(s);

        IntakeEntity i = intakes.findById(sessionId).orElseGet(() -> {
            IntakeEntity ne = new IntakeEntity(); ne.setSessionId(sessionId); return ne;
        });
        i.setZip(req.zip());
        i.setGlassPosition(req.glassPosition());
        i.setDamageType(req.damageType());
        i.setDamageLength(req.damageLengthInches());
        i.setImageUrl(req.imageUrl());
        try {
            Vehicle v = req.vehicle();
            i.setVehicleJson(v==null ? null : om.writeValueAsString(v));
        } catch (Exception e) { throw new RuntimeException(e); }
        intakes.save(i);

        Map<String,String> missing = new LinkedHashMap<>();
        if (i.getZip()==null) missing.put("zip","required");
        if (i.getVehicleJson()==null) missing.put("vehicle","required");
        if (i.getGlassPosition()==null) missing.put("glassPosition","required");

        return new CreateResponse(sessionId, missing, null);
    }
}
