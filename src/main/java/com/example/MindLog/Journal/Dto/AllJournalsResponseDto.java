package com.example.MindLog.Journal.Dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class AllJournalsResponseDto {
    List<JournalListItemDto> journals;
}
