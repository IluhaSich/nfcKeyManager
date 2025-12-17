package com.example.nfckeymanager.dto.response;

import com.example.nfckeymanager.entity.AccessLevel;

import java.util.List;

public record UserResponse(
        String id,
        String fullName,
        String groupName,
        Integer course,
        AccessLevel accessLevel,
        List<Long> takenKeyIds
) {}
