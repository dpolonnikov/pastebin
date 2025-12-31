package ru.polonnikov.pastebin.service;

import org.springframework.stereotype.Service;
import ru.polonnikov.pastebin.model.Link;
import ru.polonnikov.pastebin.service.interfaces.TextLinkGenerationService;

@Service
public class TextLinkGenerationImpl implements TextLinkGenerationService {
    @Override
    public Link generateLink(String name) {
        String linkText = "paste" + name;
        Link link = new Link();
        link.setLink(linkText);
        return link;
    }
}
