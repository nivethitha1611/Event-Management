package com.example.eventmgmt.controller;

import com.example.eventmgmt.dto.*;
import com.example.eventmgmt.service.RegistrationService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/registrations")
public class RegistrationController {

    private final RegistrationService registrationService;

    public RegistrationController(RegistrationService registrationService) {
        this.registrationService = registrationService;
    }

    @PostMapping
    public RegistrationResponse register(@Valid @RequestBody RegistrationCreateRequest request) {
        return registrationService.register(request);
    }

    @PostMapping("/check-in")
    public CheckInResponse checkIn(@Valid @RequestBody CheckInRequest request) {
        return registrationService.checkIn(request);
    }

    @GetMapping("/event/{eventId}")
    public List<RegistrationResponse> listByEvent(@PathVariable Long eventId) {
        return registrationService.listByEvent(eventId);
    }
}
