package com.example.eventmgmt.dto;

import java.time.LocalDateTime;

public record EventResponse(
        Long id,
        String name,
        String location,
        LocalDateTime eventDate,
        Integer capacity,
        long registrationsCount
) {}
