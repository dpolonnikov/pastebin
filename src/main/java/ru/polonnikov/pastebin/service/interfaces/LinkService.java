package ru.polonnikov.pastebin.service.interfaces;

import ru.polonnikov.pastebin.model.Link;

public interface LinkService {
    Link saveLink(Link link);
    Link createLink(String link);
}
