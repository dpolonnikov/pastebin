package ru.polonnikov.pastebin.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import ru.polonnikov.pastebin.dto.UserAddDTO;
import ru.polonnikov.pastebin.dto.UserGetDTO;
import ru.polonnikov.pastebin.dto.UserSavedDTO;
import ru.polonnikov.pastebin.exception.UserNotFoundException;
import ru.polonnikov.pastebin.mapper.UserMapper;
import ru.polonnikov.pastebin.model.Link;
import ru.polonnikov.pastebin.model.User;
import ru.polonnikov.pastebin.repository.UserRepository;
import ru.polonnikov.pastebin.service.interfaces.UserInteractionService;

@Service
@Slf4j
@RequiredArgsConstructor
public class UserInteractionServiceImpl implements UserInteractionService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;
    @Override
    public User saveUser(User user) {
        return userRepository.save(user);
    }

    @Override
    public User getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(()->new UserNotFoundException("User with id " + id + " not found"));
    }

    @Override
    public UserSavedDTO saveUserToDb(UserAddDTO userAddDTO) {
        User user = userMapper.toUserEntity(userAddDTO);
        User savedUser = userRepository.save(user);
        log.info("Saved user: {} ", savedUser);
        return userMapper.toUserSavedDTO(user);
    }

    @Override
    public UserGetDTO getUserFromDbById(Long id) {
        User user = getUserById(id);
        return userMapper.toUserGetDTO(user);
    }

    @Override
    public User saveLinkToUser(Long id, Link link) {
        User user = getUserById(id);
        user.getLinkList().add(link);
        return user;
    }

    @Override
    public User getUserByLink(String link) {
        return userRepository.findByLinkUrl(link)
                .orElseThrow(()->new UserNotFoundException("User not found by link " + link));
    }


}
