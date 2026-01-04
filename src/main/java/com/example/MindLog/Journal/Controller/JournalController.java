package com.example.MindLog.Journal.Controller;

import com.example.MindLog.Journal.Dto.*;
import com.example.MindLog.Journal.Service.JournalService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/journals")
public class JournalController {

    private final JournalService journalService;
    public JournalController(JournalService journalService){
        this.journalService = journalService;
    }

    @GetMapping("/{journalId}")
    public ResponseEntity<JournalDetailDto> getJournal(@PathVariable String journalId){
        JournalDetailDto journalResponseDto =  journalService.getJournal(journalId);

        return ResponseEntity.status(HttpStatus.OK).body(journalResponseDto);
    }


    @GetMapping
    public ResponseEntity<AllJournalsResponseDto> getAllJournals(@RequestParam String userId){
        AllJournalsResponseDto journalResponseDto =  journalService.getAllJournals(userId);

        return ResponseEntity.status(HttpStatus.OK).body(journalResponseDto);
    }

    @PostMapping("/createJournal")
    public ResponseEntity<JournalListItemDto> createJournal(@Valid @RequestBody JournalRequestDto request){

        JournalListItemDto journalListItemDto = journalService.createJournal(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(journalListItemDto);
    }

    @PutMapping("/{journalId}")
    public ResponseEntity<JournalListItemDto> updateJournal(
            @PathVariable String journalId,
            @Valid @RequestBody JournalUpdateRequestDto request){

        request.setJournalId(journalId);
        JournalListItemDto journalListItemDto = journalService.updateJournal(request);
        return ResponseEntity.ok(journalListItemDto);
    }

    @DeleteMapping("/{journalId}")
    public ResponseEntity<JournalListItemDto> deleteJournal(
            @PathVariable String journalId,
            @RequestParam String userId){ // later maybe we can get from securityContext ... think

        journalService.deleteJournal(journalId, userId);
        return ResponseEntity.noContent().build();
    }
}
