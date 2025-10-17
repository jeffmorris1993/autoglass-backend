package com.safelite.autoglass.services;
import com.safelite.autoglass.dto.UploadsDTO.*;

public interface UploadsService {
    PresignUploadResponse presign(PresignUploadRequest req);
}
