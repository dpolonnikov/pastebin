package ru.polonnikov.pastebin.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.polonnikov.pastebin.model.Link;

public interface LinkRepository extends JpaRepository<Link, Long> {
}
