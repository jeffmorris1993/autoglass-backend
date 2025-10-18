package com.safelite.autoglass.controllers;

import com.safelite.autoglass.dto.UploadsDTO.*;
import com.safelite.autoglass.services.UploadsService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class UploadsController {
    private final UploadsService uploads;

    @PostMapping("/uploads/presign")
    public PresignUploadResponse presign(@RequestBody PresignUploadRequest req) {
        return uploads.presign(req);
    }
}
