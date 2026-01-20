package com.example.eventmgmt.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record RegistrationCreateRequest(
        @NotNull Long eventId,
        @NotBlank String attendeeName,
        @NotBlank @Email String attendeeEmail
) {}
