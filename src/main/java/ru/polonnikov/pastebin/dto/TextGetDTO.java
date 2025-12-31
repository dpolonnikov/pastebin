package ru.polonnikov.pastebin.dto;

import ru.polonnikov.pastebin.model.User;

import java.time.LocalDateTime;

public record TextGetDTO(
        String text,
        User user
) {
}
