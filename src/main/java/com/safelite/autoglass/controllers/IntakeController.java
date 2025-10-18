package com.safelite.autoglass.controllers;

import com.safelite.autoglass.app.IntakeAppService;
import com.safelite.autoglass.dto.IntakeDTO.*;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class IntakeController {
    private final IntakeAppService intake;

    @PostMapping("/intake")
    public CreateResponse create(@Valid @RequestBody CreateRequest req) {
        return intake.create(req);
    }

    @PatchMapping("/intake/{sessionId}")
    public CreateResponse update(@PathVariable String sessionId, @Valid @RequestBody UpdateRequest req) {
        return intake.update(sessionId, req);
    }
}
