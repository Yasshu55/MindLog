package com.example.MindLog.Journal.Mapper;

import com.example.MindLog.Journal.Dto.JournalDetailDto;
import com.example.MindLog.Journal.Dto.JournalListItemDto;
import com.example.MindLog.Journal.Entity.Journal;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface JournalMapper {

    @Mapping(source = "id", target = "id")
    @Mapping(source = "title", target = "title")
    @Mapping(source = "content", target = "content")
    JournalDetailDto toDto(Journal journal);

    @Mapping(target = "id", source = "id")
    @Mapping(target = "title", source = "title")
    @Mapping(target = "content", source = "content")
    @Mapping(target = "createdAt", source = "createdAt")
    JournalListItemDto toListItemDto(Journal journal);

    List<JournalListItemDto> toDtoList(List<Journal> journals);
}
