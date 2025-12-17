package com.example.nfckeymanager.controller;

import com.example.nfckeymanager.controller.contracts.UserControllerInterface;
import com.example.nfckeymanager.dto.request.UserRequest;
import com.example.nfckeymanager.dto.response.DebtorResponse;
import com.example.nfckeymanager.dto.response.UserResponse;
import com.example.nfckeymanager.service.KeyService;
import com.example.nfckeymanager.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController implements UserControllerInterface {

    private final UserService userService;
    private final KeyService keyService;

    public UserController(UserService userService, KeyService keyService) {
        this.userService = userService;
        this.keyService = keyService;
    }

    @GetMapping("/debtors")
    public List<DebtorResponse> getDebtors() {
        return keyService.getDebtors();
    }


    @Override
    public UserResponse create(UserRequest userRequest) {
        return userService.create(userRequest);
    }

    @Override
    public ResponseEntity<Void> delete(String id) {
        userService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @Override
    public UserResponse update(String id, UserRequest userRequest) {
        return userService.update(id, userRequest);
    }

    @Override
    public UserResponse getById(String id) {
        return userService.getById(id);
    }

    @Override
    public List<UserResponse> getAll() {
        return userService.getAll();
    }
}
