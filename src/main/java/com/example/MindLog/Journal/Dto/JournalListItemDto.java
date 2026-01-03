package com.example.MindLog.Journal.Dto;


import lombok.Data;

import java.time.LocalDateTime;

@Data
public class JournalListItemDto {
    private String id;
    private String title;
    private String content;
    private LocalDateTime createdAt;
}
