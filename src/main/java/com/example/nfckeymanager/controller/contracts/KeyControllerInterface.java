package com.example.nfckeymanager.controller.contracts;


import com.example.nfckeymanager.dto.request.KeyRequest;
import com.example.nfckeymanager.dto.response.KeyResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

public interface KeyControllerInterface {

    @PostMapping()
    KeyResponse create(@RequestBody KeyRequest keyRequest);

    @DeleteMapping("/{id}")
    ResponseEntity<Void> delete(@PathVariable Long id);

    @PutMapping("/{id}")
    KeyResponse update(@PathVariable Long id, @RequestBody KeyRequest keyRequest);

    @GetMapping("/{id}")
    KeyResponse getById(@PathVariable Long id);

    @GetMapping()
    List<KeyResponse> getAll();
}
