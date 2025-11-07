package com.healthcare.registration.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ErrorResponse {

    private String messageId;
    private String subject;
    private String message;
    private String button;
    private LocalDateTime timestamp;
    private List<String> details;

    public static ErrorResponse validationError(List<String> details) {
        return ErrorResponse.builder()
                .messageId("E-01")
                .subject("Validation Error")
                .message("Please fill in all required fields or correct invalid data.")
                .button("Retry")
                .timestamp(LocalDateTime.now())
                .details(details)
                .build();
    }

    public static ErrorResponse emailAlreadyRegistered() {
        return ErrorResponse.builder()
                .messageId("E-02")
                .subject("Email Already Registered")
                .message("This email is already registered. Please use a different email or log in.")
                .button("Retry")
                .timestamp(LocalDateTime.now())
                .build();
    }

    public static ErrorResponse internalServerError() {
        return ErrorResponse.builder()
                .messageId("E-00")
                .subject("Internal Server Error")
                .message("An unexpected error occurred. Please try again later.")
                .button("Retry")
                .timestamp(LocalDateTime.now())
                .build();
    }
}
