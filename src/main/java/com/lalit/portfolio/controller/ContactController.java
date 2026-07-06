package com.lalit.portfolio.controller;

import com.lalit.portfolio.dto.ContactRequestDTO;
import com.lalit.portfolio.dto.ContactResponseDTO;
import com.lalit.portfolio.service.ContactService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/contact")
@RequiredArgsConstructor
public class ContactController {

    private final ContactService contactService;

    @PostMapping
    public ResponseEntity<ContactResponseDTO> submitContactForm(
            @Valid @RequestBody ContactRequestDTO request) {
        ContactResponseDTO response = contactService.submitContactMessage(request);
        return ResponseEntity.ok(response);
    }
}