package com.example.eventmgmt.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "registrations",
       indexes = {
           @Index(name = "idx_reg_event", columnList = "event_id"),
           @Index(name = "idx_reg_qr", columnList = "qr_token")
       },
       uniqueConstraints = {
           @UniqueConstraint(name="uq_event_email", columnNames = {"event_id", "attendee_email"}),
           @UniqueConstraint(name="uq_qr_token", columnNames = {"qr_token"})
       })
public class RegistrationEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Many registrations -> one event
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name="event_id", nullable=false)
    private EventEntity event;

    @Column(name="attendee_name", nullable=false, length=120)
    private String attendeeName;

    @Column(name="attendee_email", nullable=false, length=160)
    private String attendeeEmail;

    @Column(name="qr_token", nullable=false, length=80)
    private String qrToken;

    @Column(nullable=false)
    private boolean checkedIn = false;

    private LocalDateTime checkInTime;

    @Column(nullable=false)
    private LocalDateTime createdAt = LocalDateTime.now();

    // getters/setters
    public Long getId() { return id; }
    public EventEntity getEvent() { return event; }
    public String getAttendeeName() { return attendeeName; }
    public String getAttendeeEmail() { return attendeeEmail; }
    public String getQrToken() { return qrToken; }
    public boolean isCheckedIn() { return checkedIn; }
    public LocalDateTime getCheckInTime() { return checkInTime; }
    public LocalDateTime getCreatedAt() { return createdAt; }

    public void setId(Long id) { this.id = id; }
    public void setEvent(EventEntity event) { this.event = event; }
    public void setAttendeeName(String attendeeName) { this.attendeeName = attendeeName; }
    public void setAttendeeEmail(String attendeeEmail) { this.attendeeEmail = attendeeEmail; }
    public void setQrToken(String qrToken) { this.qrToken = qrToken; }
    public void setCheckedIn(boolean checkedIn) { this.checkedIn = checkedIn; }
    public void setCheckInTime(LocalDateTime checkInTime) { this.checkInTime = checkInTime; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
