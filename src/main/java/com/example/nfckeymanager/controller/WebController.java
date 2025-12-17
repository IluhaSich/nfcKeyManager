package com.example.nfckeymanager.controller;

import com.example.nfckeymanager.service.KeyAuditService;
import com.example.nfckeymanager.service.KeyService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/web")
public class WebController {

    private final KeyService keyService;
    private final KeyAuditService auditService;

    public WebController(KeyService keyService,
                         KeyAuditService auditService) {
        this.keyService = keyService;
        this.auditService = auditService;
    }

    @GetMapping("/debtors")
    public String debtors(Model model) {
        model.addAttribute("debtors", keyService.getDebtors());
        return "debtors";
    }

    @GetMapping("/keys/{id}/history")
    public String keyHistory(@PathVariable Long id, Model model) {
        model.addAttribute("history", auditService.getKeyHistory(id));
        model.addAttribute("keyId", id);
        return "key-history";
    }
}
