package ru.polonnikov.pastebin.service.interfaces;

import ru.polonnikov.pastebin.model.Link;

public interface TextLinkGenerationService {
   Link generateLink(String name);
}
