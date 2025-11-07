package com.healthcare.registration.service;

import com.healthcare.registration.dto.RegistrationRequest;
import com.healthcare.registration.dto.RegistrationResponse;
import com.healthcare.registration.exception.EmailAlreadyExistsException;
import com.healthcare.registration.model.User;
import com.healthcare.registration.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Slf4j
public class RegistrationService {

    private final UserRepository userRepository;
    private final PasswordEncryptionService passwordEncryptionService;

    @Transactional
    public RegistrationResponse registerUser(RegistrationRequest request) {
        log.info("Starting user registration for email: {}", request.getEmail());

        if (userRepository.existsByEmail(request.getEmail())) {
            log.warn("Registration failed: Email already exists - {}", request.getEmail());
            throw new EmailAlreadyExistsException("Email is already registered: " + request.getEmail());
        }

        String encryptedPassword = passwordEncryptionService.encryptPassword(request.getPassword());

        User user = User.builder()
                .name(request.getName())
                .email(request.getEmail())
                .password(encryptedPassword)
                .termsAccepted(request.getTermsAccepted())
                .build();

        User savedUser = userRepository.save(user);
        log.info("User registered successfully with ID: {}", savedUser.getId());

        return RegistrationResponse.success(
                savedUser.getId(),
                savedUser.getName(),
                savedUser.getEmail()
        );
    }
}
