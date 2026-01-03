package ru.polonnikov.pastebin.service;

import org.springframework.stereotype.Service;
import ru.polonnikov.pastebin.model.Link;
import ru.polonnikov.pastebin.service.interfaces.TextLinkGenerationService;
import ru.polonnikov.pastebin.utils.Base64Encoding;

import java.time.LocalDateTime;


@Service
public class TextLinkGenerationImpl implements TextLinkGenerationService {
    @Override
    public Link generateLink(Long id, LocalDateTime requestTime) {
        String hashLink = Base64Encoding.encodeString(String.valueOf(id), requestTime);
        Link link = new Link();
        link.setLink(hashLink);
        return link;
    }
}
