package ru.polonnikov.pastebin.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.polonnikov.pastebin.model.Link;
import ru.polonnikov.pastebin.model.User;

public interface UserRepository extends JpaRepository<User, Long> {
    User findByLinkListContaining(Link link);
}
