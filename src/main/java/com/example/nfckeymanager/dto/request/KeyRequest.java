package com.example.nfckeymanager.dto.request;

import com.example.nfckeymanager.entity.AccessLevel;

public record KeyRequest(
        String roomNumber,
        AccessLevel accessLevel
) {}
