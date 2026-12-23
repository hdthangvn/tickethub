package com.tickethub.tickethub.user.application;

import com.tickethub.tickethub.user.domain.User;
import com.tickethub.tickethub.user.infrastructure.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.tickethub.tickethub.shared.error.ApiException;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtService jwtService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    @Transactional
    public User register(String email, String rawPassword, String fullName) {
        String normalizedEmail = email.trim().toLowerCase();
        if (userRepository.existsByEmail(normalizedEmail)) {
            // Tạm dùng ResponseStatusException, phần 1.6 sẽ đổi sang lỗi riêng của dự án
            throw ApiException.conflict("EMAIL_ALREADY_USED", "Email đã được sử dụng");
        }
        User user = User.register(normalizedEmail, passwordEncoder.encode(rawPassword), fullName);
        return userRepository.save(user);
    }

    @Transactional(readOnly = true)
    public String login(String email, String rawPassword) {
        String normalizedEmail = email.trim().toLowerCase();
        User user = userRepository.findByEmail(normalizedEmail)
                .filter(u -> passwordEncoder.matches(rawPassword, u.getPasswordHash()))
                .orElseThrow(() -> ApiException.unauthorized(
                        "INVALID_CREDENTIALS", "Email hoặc mật khẩu không đúng"));
        return jwtService.generateToken(user);
    }
}