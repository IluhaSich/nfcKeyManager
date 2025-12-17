package com.example.nfckeymanager.controller;

import com.example.nfckeymanager.controller.contracts.KeyControllerInterface;
import com.example.nfckeymanager.dto.request.KeyRequest;
import com.example.nfckeymanager.dto.response.KeyAuditResponse;
import com.example.nfckeymanager.dto.response.KeyResponse;
import com.example.nfckeymanager.service.KeyAuditService;
import com.example.nfckeymanager.service.KeyService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/key")
public class KeyController implements KeyControllerInterface {
    private final KeyService keyService;
    private final KeyAuditService keyAuditService;

    public KeyController(KeyService keyService, KeyAuditService keyAuditService) {
        this.keyService = keyService;
        this.keyAuditService = keyAuditService;
    }

    @GetMapping("/{roomNumber}/take/{userId}")
    public KeyResponse takeKey(@PathVariable String roomNumber,
                               @PathVariable String userId) {
        return keyService.takeKey(roomNumber, userId);
    }

    @GetMapping("/{roomNumber}/return/{userId}")
    public KeyResponse returnKey(@PathVariable String roomNumber,
                                 @PathVariable String userId) {
        return keyService.returnKey(roomNumber, userId);
    }

    @GetMapping("/{id}/history")
    public List<KeyAuditResponse> getKeyHistory(@PathVariable Long id) {
        return keyAuditService.getKeyHistory(id);
    }

    @GetMapping("/isfree/{roomNumber}")
    public Boolean isFreeByRoomNumber(@PathVariable String roomNumber) {
        return keyService.isFree(roomNumber);
    }


    @Override
    public KeyResponse create(@RequestBody KeyRequest keyRequest) {
        return keyService.create(keyRequest);
    }

    @Override
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        keyService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @Override
    public KeyResponse update(@PathVariable Long id,
                              @RequestBody KeyRequest keyRequest) {
        return keyService.update(id, keyRequest);
    }

    @Override
    public KeyResponse getById(@PathVariable Long id) {
        return keyService.getById(id);
    }


    @Override
    public List<KeyResponse> getAll() {
        return keyService.getAll();
    }
}
