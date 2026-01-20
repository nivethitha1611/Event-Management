package com.example.eventmgmt.dto;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public record EventCreateRequest(
        @NotBlank String name,
        @NotBlank String location,
        @NotNull @Future LocalDateTime eventDate,
        @NotNull @Min(1) Integer capacity
) {}
