package com.mserv.usuarios.domain.service;

import com.mserv.usuarios.application.port.in.CreateUserUseCase;
import com.mserv.usuarios.application.port.out.UserRepositoryPort;
import com.mserv.usuarios.domain.model.User;
import com.mserv.usuarios.infraestructure.exception.EmailAlreadyExistsException;
import com.mserv.usuarios.infraestructure.exception.PasswordMismatchException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
public class UserService implements CreateUserUseCase {

    private final UserRepositoryPort userRepositoryPort;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepositoryPort userRepositoryPort, PasswordEncoder passwordEncoder) {
        this.userRepositoryPort = userRepositoryPort;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public User createUser(String email, User user) {
        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("Email cannot be empty");
        }
        if (user.getPasswordHash() == null || user.getPasswordHash().isBlank()) {
            throw new IllegalArgumentException("Password cannot be empty");
        }
        if (userRepositoryPort.existsByEmail(email)) {
            throw new EmailAlreadyExistsException("Email already exists: " + email);
        }
        String encodedPassword = passwordEncoder.encode(user.getPasswordHash());
        user.setPasswordHash(encodedPassword);
        if (user.getActive() == null) {
            user.setActive(true);
        }
        if (user.getCreateAt() == null) {
            user.setCreateAt(Instant.now());
        }
        return userRepositoryPort.save(user);
    }
}
