package ru.polonnikov.pastebin.service.interfaces;

import ru.polonnikov.pastebin.dto.*;
import ru.polonnikov.pastebin.model.Link;
import ru.polonnikov.pastebin.model.User;

public interface UserInteractionService {
    User saveUser(User user);
    User getUserById(Long id);
    UserSavedDTO saveUserToDb(UserAddDTO userAddDTO);
    UserGetDTO getUserFromDbById(Long id);
    User saveLinkToUser(Long id, Link link);
    User getUserByLink(String link);
}
