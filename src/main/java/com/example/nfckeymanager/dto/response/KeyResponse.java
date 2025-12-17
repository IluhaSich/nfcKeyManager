package com.example.nfckeymanager.dto.response;

import com.example.nfckeymanager.entity.AccessLevel;

import java.time.LocalDateTime;

public record KeyResponse(
        Long id,
        String roomNumber,
        AccessLevel accessLevel,
        String ownerId,
        LocalDateTime takenAt
) {}
