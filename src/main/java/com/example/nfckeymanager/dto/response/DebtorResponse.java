package com.example.nfckeymanager.dto.response;

import java.time.LocalDateTime;

public record DebtorResponse(
        String userId,
        String fullName,
        Long keyId,
        String roomNumber,
        LocalDateTime takenAt
) {
}
