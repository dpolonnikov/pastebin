package ru.polonnikov.pastebin.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import ru.polonnikov.pastebin.model.Link;
import ru.polonnikov.pastebin.model.User;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    @Query("SELECT u FROM User u JOIN u.linkList l WHERE l.link = :link")
    Optional<User> findByLinkUrl(@Param("link") String link);
}
