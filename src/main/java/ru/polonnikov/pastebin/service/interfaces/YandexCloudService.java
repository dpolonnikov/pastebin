package ru.polonnikov.pastebin.service.interfaces;

import ru.polonnikov.pastebin.dto.TextUploadDTO;
import ru.polonnikov.pastebin.model.Link;

import java.io.IOException;

public interface YandexCloudService {
    void uploadTextToBucket(TextUploadDTO text, Link link);
    String getTextFromBucket(Link link) throws IOException;
}
