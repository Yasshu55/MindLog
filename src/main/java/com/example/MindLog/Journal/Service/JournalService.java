package com.example.MindLog.Journal.Service;

import com.example.MindLog.Journal.Dto.*;

public interface JournalService {
    JournalListItemDto createJournal(JournalRequestDto requestDto);
    AllJournalsResponseDto getAllJournals(String id);
    JournalDetailDto getJournal(String journalId);
    JournalListItemDto updateJournal(JournalUpdateRequestDto requestDto);
    void deleteJournal(String journalId, String userId);
}
