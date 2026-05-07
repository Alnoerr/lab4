package org.example.springlab4.service;

import lombok.RequiredArgsConstructor;
import org.example.springlab4.exception.EmailAlreadyExistsException;
import org.example.springlab4.model.dto.RegisterRequest;
import org.example.springlab4.model.entity.User;
import org.example.springlab4.model.enums.UserRole;
import org.example.springlab4.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public void register(RegisterRequest request) {
        registerWithRole(request, UserRole.ROLE_USER);
    }

    public void registerAdmin(RegisterRequest request) {
        registerWithRole(request, UserRole.ROLE_ADMIN);
    }

    private void registerWithRole(RegisterRequest request, UserRole role) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new EmailAlreadyExistsException("Пользователь с таким email уже существует");
        }

        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(role);
        user.setCreatedAt(LocalDateTime.now());
        userRepository.save(user);
    }
}
