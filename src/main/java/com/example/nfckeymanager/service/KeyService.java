package com.example.nfckeymanager.service;

import com.example.nfckeymanager.dto.request.KeyRequest;
import com.example.nfckeymanager.dto.response.DebtorResponse;
import com.example.nfckeymanager.dto.response.KeyResponse;
import com.example.nfckeymanager.entity.KeyAction;
import com.example.nfckeymanager.entity.KeyAuditEntity;
import com.example.nfckeymanager.entity.KeyEntity;
import com.example.nfckeymanager.entity.UserEntity;
import com.example.nfckeymanager.repository.KeyAuditRepository;
import com.example.nfckeymanager.repository.KeyRepository;
import com.example.nfckeymanager.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class KeyService {

    private final KeyRepository keyRepository;
    private final UserRepository userRepository;
    private final KeyAuditService keyAuditService;

    public KeyService(KeyRepository keyRepository, UserRepository userRepository, KeyAuditService keyAuditService) {
        this.keyRepository = keyRepository;
        this.userRepository = userRepository;
        this.keyAuditService = keyAuditService;
    }

    public boolean isFree(String roomNumber){
        return keyRepository.findByRoomNumber(roomNumber).getOwner().equals(null);
    }

    @Transactional
    public KeyResponse takeKey(String roomNumber, String userId) {


        KeyEntity key = keyRepository.findByRoomNumber(roomNumber);
//        KeyEntity key = keyRepository.findById(keyId)
//                .orElseThrow(() -> new EntityNotFoundException("Key not found"));

        if (key.getOwner() != null) {
            throw new IllegalStateException("Key already taken");
        }

        UserEntity user = userRepository.findById(userId)
                .orElseThrow(() -> new EntityNotFoundException("User not found"));

        if (user.getAccessLevel().ordinal() < key.getAccessLevel().ordinal()) {
            throw new IllegalStateException("Access level is too low");
        }

        key.setOwner(user);
        key.setTakenAt(LocalDateTime.now());

        keyAuditService.log(key, user, KeyAction.TAKE);

        return toResponse(key);
    }

    @Transactional
    public KeyResponse returnKey(String roomNumber, String userId) {

        KeyEntity key = keyRepository.findByRoomNumber(roomNumber);
//        KeyEntity key = keyRepository.findById(keyId)
//                .orElseThrow(() -> new EntityNotFoundException("Key not found"));

        if (key.getOwner() == null) {
            throw new IllegalStateException("Key is not taken");
        }

        if (!key.getOwner().getId().equals(userId)) {
            throw new IllegalStateException("Only owner can return the key: " + userId);
        }

        UserEntity user = key.getOwner();

        key.setOwner(null);
        key.setTakenAt(null);

        keyAuditService.log(key, user, KeyAction.RETURN);

        return toResponse(key);
    }

    public List<DebtorResponse> getDebtors() {
        return keyRepository.findAllTakenKeys()
                .stream()
                .map(k -> new DebtorResponse(
                        k.getOwner().getId(),
                        k.getOwner().getFullName(),
                        k.getId(),
                        k.getRoomNumber(),
                        k.getTakenAt()
                ))
                .toList();
    }



    public KeyResponse create(KeyRequest request) {
        KeyEntity entity = new KeyEntity();
        entity.setRoomNumber(request.roomNumber());
        entity.setAccessLevel(request.accessLevel());

        return toResponse(keyRepository.save(entity));
    }

    public void delete(Long id) {
        if (!keyRepository.existsById(id)) {
            throw new EntityNotFoundException("Key not found");
        }
        keyRepository.deleteById(id);
    }

    @Transactional
    public KeyResponse update(Long id, KeyRequest request) {
        KeyEntity entity = keyRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Key not found"));

        entity.setRoomNumber(request.roomNumber());
        entity.setAccessLevel(request.accessLevel());

        return toResponse(keyRepository.save(entity));
    }

    public KeyResponse getById(Long id) {
        return keyRepository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new EntityNotFoundException("Key not found"));
    }

    public List<KeyResponse> getAll() {
        List<KeyEntity> keys = new ArrayList<>();
        keyRepository.findAll().forEach(keys::add);

        return keys.stream()
                .map(this::toResponse)
                .toList();
    }


    private KeyResponse toResponse(KeyEntity entity) {
        return new KeyResponse(
                entity.getId(),
                entity.getRoomNumber(),
                entity.getAccessLevel(),
                entity.getOwner() != null ? entity.getOwner().getId() : null,
                entity.getTakenAt()
        );
    }
}
