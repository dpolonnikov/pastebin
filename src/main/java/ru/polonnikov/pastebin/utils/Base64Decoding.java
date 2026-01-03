package ru.polonnikov.pastebin.utils;
import java.util.Base64;

public class Base64Decoding {
    public static String decodeString(String encodedString) {
        byte[] decodedBytes = Base64.getDecoder().decode(encodedString);
        return new String(decodedBytes);
    }
}
