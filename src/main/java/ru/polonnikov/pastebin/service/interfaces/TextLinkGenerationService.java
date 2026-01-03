package ru.polonnikov.pastebin.service.interfaces;

import ru.polonnikov.pastebin.model.Link;

import java.time.LocalDateTime;

public interface TextLinkGenerationService {
   Link generateLink(Long id, LocalDateTime requestTime);
}
