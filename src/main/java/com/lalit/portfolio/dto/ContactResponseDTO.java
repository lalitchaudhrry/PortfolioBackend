package com.lalit.portfolio.dto;

public record ContactResponseDTO(
        String message,
        boolean success
) {
    public static ContactResponseDTO success(String message) {
        return new ContactResponseDTO(message, true);
    }

    public static ContactResponseDTO failure(String message) {
        return new ContactResponseDTO(message, false);
    }
}