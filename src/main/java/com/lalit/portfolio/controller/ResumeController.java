package com.lalit.portfolio.controller;

import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/resume")
public class ResumeController {

    private static final String RESUME_FILENAME = "Lalit_Chaudhary_Resume.pdf";

    @GetMapping
    public ResponseEntity<Resource> downloadResume() {
        Resource resource = new ClassPathResource("static/" + RESUME_FILENAME);

        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_PDF)
                .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"" + RESUME_FILENAME + "\"")
                .body(resource);
    }
}