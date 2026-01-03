package com.example.MindLog.Journal.Service;

import com.example.MindLog.Journal.Dto.AllJournalsResponseDto;
import com.example.MindLog.Journal.Dto.JournalDetailDto;
import com.example.MindLog.Journal.Dto.JournalListItemDto;
import com.example.MindLog.Journal.Dto.JournalRequestDto;

public interface JournalService {
    JournalListItemDto createJournal(JournalRequestDto requestDto);
    AllJournalsResponseDto getAllJournals(String id);
    JournalDetailDto getJournal(String journalId);
}
