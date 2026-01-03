package ru.polonnikov.pastebin.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import ru.polonnikov.pastebin.model.Link;
import ru.polonnikov.pastebin.model.User;
import ru.polonnikov.pastebin.repository.LinkRepository;
import ru.polonnikov.pastebin.service.interfaces.LinkService;

@Service
@Slf4j
@RequiredArgsConstructor
public class LinkServiceImpl implements LinkService {
    private final LinkRepository linkRepository;
    @Override
    public Link saveLink(Link link) {
        return linkRepository.save(link);
    }

    @Override
    public Link createLink(String requestLink) {
        Link link = new Link();
        link.setLink(requestLink);
        return link;
    }

    @Override
    public Link addUser(User user, Link link) {
        link.setUser(user);
        return link;
    }
}
