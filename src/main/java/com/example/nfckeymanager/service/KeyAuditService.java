package com.example.nfckeymanager.service;

import com.example.nfckeymanager.dto.response.KeyAuditResponse;
import com.example.nfckeymanager.entity.*;
import com.example.nfckeymanager.repository.KeyAuditRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class KeyAuditService {

    private final KeyAuditRepository auditRepository;

    public KeyAuditService(KeyAuditRepository auditRepository) {
        this.auditRepository = auditRepository;
    }

    public void log(KeyEntity key, UserEntity user, KeyAction action) {
        KeyAuditEntity audit = new KeyAuditEntity();
        audit.setKey(key);
        audit.setUser(user);
        audit.setAction(action);
        audit.setActionTime(LocalDateTime.now());

        auditRepository.save(audit);
    }

    public List<KeyAuditResponse> getKeyHistory(Long keyId) {
        return auditRepository.findByKeyId(keyId)
                .stream()
                .map(a -> new KeyAuditResponse(
                        a.getKey().getId(),
                        a.getKey().getRoomNumber(),
                        a.getUser().getId(),
                        a.getUser().getFullName(),
                        a.getAction(),
                        a.getActionTime()
                ))
                .toList();
    }
}
