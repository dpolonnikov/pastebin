package ru.polonnikov.pastebin.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import ru.polonnikov.pastebin.dto.TextUploadDTO;
import ru.polonnikov.pastebin.model.Link;
import ru.polonnikov.pastebin.service.interfaces.YandexCloudService;
import ru.polonnikov.pastebin.utils.s3.S3PersonalClient;
import software.amazon.awssdk.core.ResponseInputStream;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.services.s3.model.GetObjectRequest;
import software.amazon.awssdk.services.s3.model.GetObjectResponse;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

@Service
@Slf4j
@RequiredArgsConstructor
public class YandexCloudServiceImpl implements YandexCloudService {
    private final S3PersonalClient s3PersonalClient;
    @Override
    public void uploadTextToBucket(TextUploadDTO text, Link link) {
        PutObjectRequest putObjectRequest = PutObjectRequest.builder()
                .bucket(s3PersonalClient.getBUCKET())
                .key(link.getLink())
                .contentType("text")
                .build();
        s3PersonalClient.s3Client().putObject(putObjectRequest, RequestBody.fromString(text.text()));
        log.info("Uploaded text: {} with link: {} ", text, link);
    }

    @Override
    public String getTextFromBucket(Link link) throws IOException {
        GetObjectRequest objectRequest = GetObjectRequest.builder()
                .bucket(s3PersonalClient.getBUCKET())
                .key(link.getLink())
                .build();

        ResponseInputStream<GetObjectResponse> inputStream = s3PersonalClient.s3Client().getObject(objectRequest);
        byte[] data = inputStream.readAllBytes();
        return new String(data, StandardCharsets.UTF_8);
    }
}
