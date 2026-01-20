package com.example.eventmgmt.dto;

import java.time.LocalDateTime;

public record CheckInResponse(
        String qrToken,
        boolean checkedIn,
        LocalDateTime checkInTime,
        String message
) {}
