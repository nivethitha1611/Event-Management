package com.example.eventmgmt.service.impl;

import com.example.eventmgmt.dto.EventCreateRequest;
import com.example.eventmgmt.dto.EventResponse;
import com.example.eventmgmt.entity.EventEntity;
import com.example.eventmgmt.exception.ResourceNotFoundException;
import com.example.eventmgmt.repository.EventRepository;
import com.example.eventmgmt.repository.RegistrationRepository;
import com.example.eventmgmt.service.EventService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EventServiceImpl implements EventService {

    private final EventRepository eventRepository;
    private final RegistrationRepository registrationRepository;

    public EventServiceImpl(EventRepository eventRepository,
                            RegistrationRepository registrationRepository) {
        this.eventRepository = eventRepository;
        this.registrationRepository = registrationRepository;
    }

    @Override
    public EventResponse create(EventCreateRequest request) {
        EventEntity e = new EventEntity();
        e.setName(request.name());
        e.setLocation(request.location());
        e.setEventDate(request.eventDate());
        e.setCapacity(request.capacity());

        EventEntity saved = eventRepository.save(e);
        return toResponse(saved, 0);
    }

    @Override
    public EventResponse getById(Long eventId) {
        EventEntity e = eventRepository.findById(eventId)
                .orElseThrow(() -> new ResourceNotFoundException("Event not found: " + eventId));
        long count = registrationRepository.countByEvent_Id(eventId);
        return toResponse(e, count);
    }

    @Override
    public List<EventResponse> getAll() {
        return eventRepository.findAll().stream()
                .map(e -> toResponse(e, registrationRepository.countByEvent_Id(e.getId())))
                .toList();
    }

    private EventResponse toResponse(EventEntity e, long registrationsCount) {
        return new EventResponse(
                e.getId(),
                e.getName(),
                e.getLocation(),
                e.getEventDate(),
                e.getCapacity(),
                registrationsCount
        );
    }
}
