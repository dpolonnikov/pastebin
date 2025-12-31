package ru.polonnikov.pastebin.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.polonnikov.pastebin.dto.LinkDTO;
import ru.polonnikov.pastebin.dto.TextGetDTO;
import ru.polonnikov.pastebin.dto.TextUploadDTO;
import ru.polonnikov.pastebin.service.interfaces.TextInteractionService;

import java.io.IOException;

@RestController
@Slf4j
@RequestMapping("/api/v1/text")
@RequiredArgsConstructor
public class TextController {
    private final TextInteractionService textService;

    @PostMapping("/upload")
    public ResponseEntity<TextUploadDTO> uploadText(@RequestParam String id, @RequestBody TextUploadDTO textUploadDTO) {
        TextUploadDTO uploadText = textService.uploadText(Long.parseLong(id), textUploadDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(uploadText);
    }

    @GetMapping("/{link}")
    public ResponseEntity<TextGetDTO> getText(@RequestBody LinkDTO link) throws IOException {
        TextGetDTO getText = textService.getText(link);
        return ResponseEntity.status(HttpStatus.OK).body(getText);
    }
}
