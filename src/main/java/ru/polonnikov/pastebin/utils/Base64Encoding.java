package ru.polonnikov.pastebin.utils;

import java.time.LocalDateTime;
import java.util.Base64;

public class Base64Encoding {
    public static String encodeString(String idString, LocalDateTime requestTime) {
        String convertString = idString+requestTime;
        return Base64.getEncoder().encodeToString(convertString.getBytes());
    }
}

