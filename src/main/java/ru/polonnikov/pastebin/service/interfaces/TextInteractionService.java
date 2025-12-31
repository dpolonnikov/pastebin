package ru.polonnikov.pastebin.service.interfaces;

import ru.polonnikov.pastebin.dto.LinkDTO;
import ru.polonnikov.pastebin.dto.TextGetDTO;
import ru.polonnikov.pastebin.dto.TextUploadDTO;

import java.io.IOException;

public interface TextInteractionService {
    TextUploadDTO uploadText(Long id, TextUploadDTO text);
    TextGetDTO getText(LinkDTO link) throws IOException;
}
