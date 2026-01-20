package com.example.eventmgmt.dto;

import java.time.LocalDateTime;

public record RegistrationResponse(
        Long id,
        Long eventId,
        String attendeeName,
        String attendeeEmail,
        String qrToken,
        boolean checkedIn,
        LocalDateTime checkInTime
) {}
