package com.example.eventmgmt.repository;

import com.example.eventmgmt.entity.EventEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EventRepository extends JpaRepository<EventEntity, Long> {
}
