package com.example.nfckeymanager.dto.request;

import com.example.nfckeymanager.entity.AccessLevel;

public record UserRequest(
        String id,
        String fullName,
        String groupName,
        Integer course,
        AccessLevel accessLevel
) {}
