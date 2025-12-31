package ru.polonnikov.pastebin.mapper;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import ru.polonnikov.pastebin.dto.LinkDTO;
import ru.polonnikov.pastebin.model.Link;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface LinkMapper {
    LinkDTO toLinkDTO(Link link);
    Link toLinkEntity(LinkDTO linkDTO);
}
