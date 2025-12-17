package com.example.nfckeymanager.service;

import com.example.nfckeymanager.dto.request.UserRequest;
import com.example.nfckeymanager.dto.response.UserResponse;
import com.example.nfckeymanager.entity.UserEntity;
import com.example.nfckeymanager.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public UserResponse create(UserRequest request) {
        if (userRepository.existsById(request.id())) {
            throw new IllegalStateException("User with this NFC tag already exists");
        }

        UserEntity entity = new UserEntity();
        entity.setId(request.id());
        entity.setFullName(request.fullName());
        entity.setGroupName(request.groupName());
        entity.setCourse(request.course());
        entity.setAccessLevel(request.accessLevel());

        return toResponse(userRepository.save(entity));
    }

    @Transactional
    public UserResponse update(String oldId, UserRequest request) {

        UserEntity existing = userRepository.findById(oldId)
                .orElseThrow(() -> new EntityNotFoundException("User not found"));

        if (oldId.equals(request.id())) {
            existing.setFullName(request.fullName());
            existing.setGroupName(request.groupName());
            existing.setCourse(request.course());
            existing.setAccessLevel(request.accessLevel());
            return toResponse(existing);
        }

        if (userRepository.existsById(request.id())) {
            throw new IllegalStateException("New NFC tag already in use");
        }

        UserEntity newUser = new UserEntity();
        newUser.setId(request.id());
        newUser.setFullName(request.fullName());
        newUser.setGroupName(request.groupName());
        newUser.setCourse(request.course());
        newUser.setAccessLevel(request.accessLevel());

        existing.getTakenKeys().forEach(key -> key.setOwner(newUser));

        userRepository.delete(existing);
        userRepository.save(newUser);

        return toResponse(newUser);
    }

    public void delete(String id) {
        UserEntity user = userRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("User not found"));

        if (!user.getTakenKeys().isEmpty()) {
            throw new IllegalStateException("User has taken keys");
        }

        userRepository.delete(user);
    }


    public UserResponse getById(String id) {
        return userRepository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new EntityNotFoundException("User not found"));
    }

    public List<UserResponse> getAll() {
        return ((List<UserEntity>) userRepository.findAll())
                .stream()
                .map(this::toResponse)
                .toList();
    }

    private UserResponse toResponse(UserEntity entity) {
        return new UserResponse(
                entity.getId(),
                entity.getFullName(),
                entity.getGroupName(),
                entity.getCourse(),
                entity.getAccessLevel(),
                entity.getTakenKeys()
                        .stream()
                        .map(key -> key.getId())
                        .toList()
        );
    }
}
