package com.example.eventmgmt.service;

import com.example.eventmgmt.dto.CheckInRequest;
import com.example.eventmgmt.dto.CheckInResponse;
import com.example.eventmgmt.dto.RegistrationCreateRequest;
import com.example.eventmgmt.dto.RegistrationResponse;

import java.util.List;

public interface RegistrationService {
    RegistrationResponse register(RegistrationCreateRequest request);
    CheckInResponse checkIn(CheckInRequest request);
    List<RegistrationResponse> listByEvent(Long eventId);
}
