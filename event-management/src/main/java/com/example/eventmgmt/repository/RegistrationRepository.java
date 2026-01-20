package com.example.eventmgmt.repository;

import com.example.eventmgmt.entity.RegistrationEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;

import jakarta.persistence.LockModeType;
import java.util.Optional;

public interface RegistrationRepository extends JpaRepository<RegistrationEntity, Long> {

    long countByEvent_Id(Long eventId);

    Optional<RegistrationEntity> findByQrToken(String qrToken);

    // For race-condition safe check-in (scan twice at same time)
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select r from RegistrationEntity r where r.qrToken = :qrToken")
    Optional<RegistrationEntity> findByQrTokenForUpdate(String qrToken);
}
