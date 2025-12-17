package com.example.nfckeymanager.controller.contracts;

import com.example.nfckeymanager.dto.request.UserRequest;
import com.example.nfckeymanager.dto.response.UserResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

public interface UserControllerInterface {

    @PostMapping()
    public UserResponse create(@RequestBody UserRequest userRequest);

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id);

    @PutMapping("/{id}")
    public UserResponse update(@PathVariable String id,@RequestBody UserRequest userRequest);

    @GetMapping("/{id}")
    public UserResponse getById(@PathVariable String id);

    @GetMapping()
    public List<UserResponse> getAll();
}
