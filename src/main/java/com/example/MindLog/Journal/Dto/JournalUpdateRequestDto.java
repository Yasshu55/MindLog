package com.example.MindLog.Journal.Dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class JournalUpdateRequestDto {

    private String journalId;

    @NotBlank(message = "User Id cannot be empty")
    private String userId;

    @Size(max = 100, message = "Title cannot exceed 100 characters")
    private String title;

    private String content;
}