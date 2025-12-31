package ru.polonnikov.pastebin.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import ru.polonnikov.pastebin.dto.UserAddDTO;
import ru.polonnikov.pastebin.dto.UserGetDTO;
import ru.polonnikov.pastebin.dto.UserSavedDTO;
import ru.polonnikov.pastebin.model.User;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface UserMapper {
    User toUserEntity(UserAddDTO userAddDTO);
    UserAddDTO toUserAddDTO(User user);
    UserSavedDTO toUserSavedDTO(User user);
    UserGetDTO toUserGetDTO(User user);
}
