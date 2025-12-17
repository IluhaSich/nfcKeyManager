package com.example.nfckeymanager.controller;

import com.example.nfckeymanager.dto.request.NfcRequest;
import com.example.nfckeymanager.dto.response.NfcResponse;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class NfcController {

    @PostMapping("/nfc")
    public NfcResponse handleNfc(@RequestBody NfcRequest request) {
        System.out.println("Получен tagId: " + request.tagId());
        return new NfcResponse("Сервер получил метку: " + request.tagId());
    }

    @GetMapping("/test")
    public String test() {
        return "i am alive";
    }
}