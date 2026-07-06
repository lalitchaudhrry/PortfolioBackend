package com.lalit.portfolio.service;

import com.lalit.portfolio.entity.ContactMessage;
import com.lalit.portfolio.dto.ContactRequestDTO;
import com.lalit.portfolio.dto.ContactResponseDTO;
import com.lalit.portfolio.repository.ContactMessageRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Slf4j
@Service
@RequiredArgsConstructor
public class ContactService {

    private final ContactMessageRepository contactMessageRepository;
    private final EmailService emailService;

    public ContactResponseDTO submitContactMessage(ContactRequestDTO request) {
        ContactMessage message = ContactMessage.builder()
                .name(request.name())
                .email(request.email())
                .subject(request.subject())
                .message(request.message())
                .read(false)
                .submittedAt(Instant.now())
                .build();

        ContactMessage saved = contactMessageRepository.save(message);
        log.info("Contact message saved with id={}", saved.getId());

        emailService.sendContactNotification(saved);

        return ContactResponseDTO.success(
                "Thanks for reaching out! I'll get back to you soon."
        );
    }
}