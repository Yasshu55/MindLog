package com.example.MindLog.Journal.Service.Impl;

import com.example.MindLog.Exception.ResourceNotFoundException;
import com.example.MindLog.Exception.UnauthorizedException;
import com.example.MindLog.Journal.Dto.*;
import com.example.MindLog.Journal.Entity.Journal;
import com.example.MindLog.Journal.Mapper.JournalMapper;
import com.example.MindLog.Journal.Repository.JournalRepository;
import com.example.MindLog.Journal.Service.JournalService;
import com.example.MindLog.User.Entity.Users;
import com.example.MindLog.User.Repository.UsersRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class JournalServiceImpl implements JournalService {

    private final JournalRepository journalRepository;
    private final UsersRepository usersRepository;

    private final JournalMapper journalMapper;

    JournalServiceImpl(JournalRepository journalRepository, UsersRepository usersRepository, JournalMapper journalMapper){
        this.journalRepository = journalRepository;
        this.usersRepository = usersRepository;
        this.journalMapper = journalMapper;
    }

    @Override
    public JournalListItemDto createJournal(JournalRequestDto journalRequestDto) {

        Journal journal = new Journal();
        journal.setTitle(journalRequestDto.getTitle());
        journal.setContent(journalRequestDto.getContent());
        journal.setCreatedAt(LocalDateTime.now());

        Users user = usersRepository.findById(journalRequestDto.getId()).orElseThrow(() -> new RuntimeException("User Not found"));
        journal.setUser(user);

        Journal savedJournal = journalRepository.save(journal);

        JournalListItemDto journalListItemDto = new JournalListItemDto();
        journalListItemDto.setId(savedJournal.getId());

        return journalListItemDto;
    }

    @Override
    public AllJournalsResponseDto getAllJournals(String id) {

        Users user = usersRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        List<Journal> journals =
                journalRepository.findByUser_Id(user.getId());

        List<JournalListItemDto> journalDtos =
                journalMapper.toDtoList(journals);

        AllJournalsResponseDto response = new AllJournalsResponseDto();
        response.setJournals(journalDtos);

        return response;
    }

    @Override
    public JournalDetailDto getJournal(String journalId) {

        Journal journal = journalRepository.findById(journalId)
                .orElseThrow(() -> new RuntimeException("Journal not found"));

        return journalMapper.toDto(journal);
    }

    @Override
    public JournalListItemDto updateJournal(JournalUpdateRequestDto journalRequestDto) {

        Journal journal = journalRepository.findById(journalRequestDto.getJournalId())
                .orElseThrow(() -> new RuntimeException("Journal not found"));

        if (!journal.getUser().getId().equals(journalRequestDto.getUserId())) {
            throw new RuntimeException("Unauthorized: Journal does not belong to this user");
        }

        if (journalRequestDto.getTitle() != null && !journalRequestDto.getTitle().trim().isEmpty()) {
            journal.setTitle(journalRequestDto.getTitle());
        }

        if (journalRequestDto.getContent() != null && !journalRequestDto.getContent().trim().isEmpty()) {
            journal.setContent(journalRequestDto.getContent());
        }

        Journal updatedJournal = journalRepository.save(journal);

        JournalListItemDto journalListItemDto = new JournalListItemDto();
        journalListItemDto.setId(updatedJournal.getId());
        journalListItemDto.setTitle(updatedJournal.getTitle());
        journalListItemDto.setContent(updatedJournal.getContent());
        journalListItemDto.setCreatedAt(updatedJournal.getCreatedAt());

        return journalListItemDto;
    }

    @Override
    public void deleteJournal(String journalId, String userId) {

        Journal journal = journalRepository.findById(journalId)
                .orElseThrow(() -> new ResourceNotFoundException("Journal not found with id: " + journalId));

        if (!journal.getUser().getId().equals(userId)) {
            throw new UnauthorizedException("You don't have permission to delete this journal");
        }

        journalRepository.delete(journal);
    }
}
