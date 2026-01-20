package com.example.eventmgmt.service.impl;

import com.example.eventmgmt.dto.*;
import com.example.eventmgmt.entity.EventEntity;
import com.example.eventmgmt.entity.RegistrationEntity;
import com.example.eventmgmt.exception.BadRequestException;
import com.example.eventmgmt.exception.ConflictException;
import com.example.eventmgmt.exception.ResourceNotFoundException;
import com.example.eventmgmt.repository.EventRepository;
import com.example.eventmgmt.repository.RegistrationRepository;
import com.example.eventmgmt.service.RegistrationService;
import com.example.eventmgmt.util.QrTokenGenerator;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class RegistrationServiceImpl implements RegistrationService {

    private final EventRepository eventRepository;
    private final RegistrationRepository registrationRepository;
    private final QrTokenGenerator tokenGenerator;

    public RegistrationServiceImpl(EventRepository eventRepository,
                                   RegistrationRepository registrationRepository,
                                   QrTokenGenerator tokenGenerator) {
        this.eventRepository = eventRepository;
        this.registrationRepository = registrationRepository;
        this.tokenGenerator = tokenGenerator;
    }

    @Override
    @Transactional
    public RegistrationResponse register(RegistrationCreateRequest request) {
        EventEntity event = eventRepository.findById(request.eventId())
                .orElseThrow(() -> new ResourceNotFoundException("Event not found: " + request.eventId()));

        long currentRegs = registrationRepository.countByEvent_Id(event.getId());
        if (currentRegs >= event.getCapacity()) {
            throw new ConflictException("Event capacity is full. Capacity=" + event.getCapacity());
        }

        RegistrationEntity reg = new RegistrationEntity();
        reg.setEvent(event);
        reg.setAttendeeName(request.attendeeName());
        reg.setAttendeeEmail(request.attendeeEmail());
        reg.setQrToken(tokenGenerator.generate());
        reg.setCheckedIn(false);

        try {
            RegistrationEntity saved = registrationRepository.save(reg);
            return toResponse(saved);
        } catch (DataIntegrityViolationException ex) {
            // covers duplicate email per event OR duplicate qr token
            throw new ConflictException("Duplicate registration (email already registered for this event).");
        }
    }

    @Override
    @Transactional
    public CheckInResponse checkIn(CheckInRequest request) {
        String token = request.qrToken();

        RegistrationEntity reg = registrationRepository.findByQrTokenForUpdate(token)
                .orElseThrow(() -> new BadRequestException("Invalid QR token."));

        if (reg.isCheckedIn()) {
            throw new ConflictException("Already checked-in for this QR token.");
        }

        reg.setCheckedIn(true);
        reg.setCheckInTime(LocalDateTime.now());
        registrationRepository.save(reg);

        return new CheckInResponse(
                token,
                true,
                reg.getCheckInTime(),
                "Check-in successful"
        );
    }

    @Override
    public List<RegistrationResponse> listByEvent(Long eventId) {
        // Validate event exists
        eventRepository.findById(eventId)
                .orElseThrow(() -> new ResourceNotFoundException("Event not found: " + eventId));

        return registrationRepository.findAll().stream()
                .filter(r -> r.getEvent().getId().equals(eventId))
                .map(this::toResponse)
                .toList();
    }

    private RegistrationResponse toResponse(RegistrationEntity r) {
        return new RegistrationResponse(
                r.getId(),
                r.getEvent().getId(),
                r.getAttendeeName(),
                r.getAttendeeEmail(),
                r.getQrToken(),
                r.isCheckedIn(),
                r.getCheckInTime()
        );
    }
}
