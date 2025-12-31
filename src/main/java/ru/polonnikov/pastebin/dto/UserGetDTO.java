package ru.polonnikov.pastebin.dto;

import ru.polonnikov.pastebin.model.Link;

import java.util.List;

public record UserGetDTO(
     String username,
     List<Link> linkList
) {}
