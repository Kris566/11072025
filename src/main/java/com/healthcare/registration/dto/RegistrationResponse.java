package com.healthcare.registration.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RegistrationResponse {

    private String messageId;
    private String subject;
    private String message;
    private String button;
    private LocalDateTime timestamp;
    private UserData userData;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class UserData {
        private Long id;
        private String name;
        private String email;
    }

    public static RegistrationResponse success(Long userId, String name, String email) {
        return RegistrationResponse.builder()
                .messageId("M-01")
                .subject("Registration Successful")
                .message("Your account has been created successfully.")
                .button("Log in now")
                .timestamp(LocalDateTime.now())
                .userData(UserData.builder()
                        .id(userId)
                        .name(name)
                        .email(email)
                        .build())
                .build();
    }
}
