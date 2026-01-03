package ru.polonnikov.pastebin.service.interfaces;

import ru.polonnikov.pastebin.model.Link;
import ru.polonnikov.pastebin.model.User;

public interface LinkService {
    Link saveLink(Link link);
    Link createLink(String link);
    Link addUser(User user, Link link);
}
