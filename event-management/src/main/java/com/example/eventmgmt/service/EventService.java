package com.example.eventmgmt.service;

import com.example.eventmgmt.dto.EventCreateRequest;
import com.example.eventmgmt.dto.EventResponse;

import java.util.List;

public interface EventService {
    EventResponse create(EventCreateRequest request);
    EventResponse getById(Long eventId);
    List<EventResponse> getAll();
}
