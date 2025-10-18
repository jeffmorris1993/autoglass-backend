package com.safelite.autoglass.services.mock;

import com.safelite.autoglass.dto.UploadsDTO.*;
import com.safelite.autoglass.services.UploadsService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;
import software.amazon.awssdk.auth.credentials.DefaultCredentialsProvider;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;
import software.amazon.awssdk.services.s3.presigner.S3Presigner;
import software.amazon.awssdk.services.s3.presigner.model.PresignedPutObjectRequest;
import software.amazon.awssdk.services.s3.presigner.model.PutObjectPresignRequest;

import java.time.Duration;
import java.time.Instant;
import java.util.UUID;

@Service @Profile({"mock","prod"})
public class UploadsServiceS3 implements UploadsService {

    @Value("${aws.s3.bucket}") String bucket;
    @Value("${aws.s3.region}") String region;
    @Value("${aws.s3.presignTtlMinutes}") int ttl;

    @Override
    public PresignUploadResponse presign(PresignUploadRequest req) {
        String key = "uploads/%s/%s/%s.jpg".formatted(req.sessionId(), req.purpose().toLowerCase(), UUID.randomUUID());
        try (S3Presigner presigner = S3Presigner.builder()
                .credentialsProvider(DefaultCredentialsProvider.create())
                .region(Region.of(region)).build()) {
            PutObjectRequest put = PutObjectRequest.builder().bucket(bucket).key(key).contentType("image/jpeg").build();
            PutObjectPresignRequest pre = PutObjectPresignRequest.builder()
                    .signatureDuration(Duration.ofMinutes(ttl)).putObjectRequest(put).build();
            PresignedPutObjectRequest signed = presigner.presignPutObject(pre);
            return new PresignUploadResponse(signed.url().toString(), Instant.now().plus(Duration.ofMinutes(ttl)));
        }
    }
}
