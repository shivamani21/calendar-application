package com.manitech.calendar.dto;

import java.time.LocalDateTime;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@lombok.AllArgsConstructor
@NoArgsConstructor
public class EventDto {
    private String title;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private String description;
    private Long userId;
}

