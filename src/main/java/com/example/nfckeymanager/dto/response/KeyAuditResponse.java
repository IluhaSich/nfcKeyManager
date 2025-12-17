package com.example.nfckeymanager.dto.response;

import com.example.nfckeymanager.entity.KeyAction;

import java.time.LocalDateTime;

public record KeyAuditResponse(
        Long keyId,
        String roomNumber,
        String userId,
        String userFullName,
        KeyAction action,
        LocalDateTime actionTime
) {
}
