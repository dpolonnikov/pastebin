package ru.polonnikov.pastebin.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.polonnikov.pastebin.dto.UserAddDTO;
import ru.polonnikov.pastebin.dto.UserGetDTO;
import ru.polonnikov.pastebin.dto.UserSavedDTO;
import ru.polonnikov.pastebin.model.User;
import ru.polonnikov.pastebin.service.interfaces.UserInteractionService;

@RestController
@RequiredArgsConstructor
@Slf4j
@RequestMapping("/api/v1/users")
public class UserController {
    private final UserInteractionService userService;

    @PostMapping("/add")
    public ResponseEntity<UserSavedDTO> addUser(@RequestBody UserAddDTO userAddDTO) {
        UserSavedDTO addUser = userService.saveUserToDb(userAddDTO);
        return ResponseEntity.ok(addUser);
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserGetDTO> getUserById(@PathVariable String id) {
        UserGetDTO userGetDTO = userService.getUserFromDbById(Long.parseLong(id));
        return ResponseEntity.ok(userGetDTO);
    }
}
