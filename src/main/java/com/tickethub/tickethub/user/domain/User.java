package com.tickethub.tickethub.user.domain;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(name = "password_hash", nullable = false)
    private String passwordHash;

    @Column(name = "full_name", nullable = false)
    private String fullName;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private Role role;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    // JPA bắt buộc có constructor rỗng. Để protected để code bên ngoài không gọi
    // bừa.
    protected User() {
    }

    // Cách duy nhất để tạo người dùng mới: luôn là CUSTOMER, email luôn viết
    // thường.
    public static User register(String email, String passwordHash, String fullName) {
        User user = new User();
        user.email = email.trim().toLowerCase();
        user.passwordHash = passwordHash;
        user.fullName = fullName.trim();
        user.role = Role.CUSTOMER;
        user.createdAt = Instant.now();
        return user;
    }

    public void changeRole(Role newRole) {
        this.role = newRole;
    }

    public Long getId() {
        return id;
    }

    public String getEmail() {
        return email;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public String getFullName() {
        return fullName;
    }

    public Role getRole() {
        return role;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }
}