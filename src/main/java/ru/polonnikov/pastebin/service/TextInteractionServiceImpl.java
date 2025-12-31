package ru.polonnikov.pastebin.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import ru.polonnikov.pastebin.dto.LinkDTO;
import ru.polonnikov.pastebin.dto.TextGetDTO;
import ru.polonnikov.pastebin.dto.TextUploadDTO;
import ru.polonnikov.pastebin.mapper.LinkMapper;
import ru.polonnikov.pastebin.model.Link;
import ru.polonnikov.pastebin.model.User;
import ru.polonnikov.pastebin.service.interfaces.*;

import java.io.IOException;

@Service
@Slf4j
@RequiredArgsConstructor
public class TextInteractionServiceImpl implements TextInteractionService {
    private final YandexCloudService s3Service;
    private final UserInteractionService userInteractionService;
    private final TextLinkGenerationService linkGenerationService;
    private final LinkService linkService;
    private final LinkMapper linkMapper;

    @Override
    public TextUploadDTO uploadText(Long id, TextUploadDTO text) {
        Link generateLink = linkGenerationService.generateLink(text.text());
        s3Service.uploadTextToBucket(text, generateLink);

        User user = userInteractionService.saveLinkToUser(id, generateLink);

        User savedUser = userInteractionService.saveUser(user);
        Link savedLink = linkService.saveLink(generateLink);

        log.info("Upload text: {} to link: {} from user: {} ", text, savedLink, savedUser);

        return text;
    }


    @Override
    public TextGetDTO getText(LinkDTO requestLink) throws IOException {
        Link link = linkMapper.toLinkEntity(requestLink);
        String getText = s3Service.getTextFromBucket(link);
        User user = userInteractionService.getUserByLink(link);
        TextGetDTO textGetDTO = new TextGetDTO(getText, user);
        log.info("Getted text: {}", textGetDTO);
        return textGetDTO;
    }
}
