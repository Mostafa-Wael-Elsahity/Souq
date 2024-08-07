package com.phoenix.Souq.controller;

import com.phoenix.Souq.dto.SupportTicketDto;
import com.phoenix.Souq.service.SupportTicketService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("support-ticket")
public class SupportTicketController {
    private final SupportTicketService supportTicketService;

    @Autowired
    public SupportTicketController(SupportTicketService supportTicketService) {
        this.supportTicketService = supportTicketService;
    }

    @PostMapping
    public ResponseEntity<Void> createSupportTicket(SupportTicketDto supportTicketDto) {
        supportTicketService.createSupportTicket(supportTicketDto);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> updateSupportTicket(@PathVariable Long id, SupportTicketDto supportTicketDto) {
        supportTicketService.updateSupportTicket(id, supportTicketDto);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSupportTicketById(@PathVariable Long id) {
        supportTicketService.deleteSupportTicketById(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<SupportTicketDto> getSupportTicketById(@PathVariable Long id) {
        return ResponseEntity.ok(supportTicketService.getSupportTicketById(id));
    }


}
