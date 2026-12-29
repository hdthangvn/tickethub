package com.tickethub.tickethub.user.application;

import com.tickethub.tickethub.shared.error.ApiException;
import com.tickethub.tickethub.user.domain.Role;
import com.tickethub.tickethub.user.domain.User;
import com.tickethub.tickethub.user.infrastructure.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Transactional(readOnly = true)
    public User getById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> ApiException.notFound("USER_NOT_FOUND", "Không tìm thấy người dùng"));
    }

    @Transactional
    public User changeRole(Long actorId, Long targetId, Role newRole) {
        if (actorId.equals(targetId)) {
            throw ApiException.badRequest("CANNOT_CHANGE_OWN_ROLE", "Không thể tự đổi vai trò của chính mình");
        }
        User user = getById(targetId);
        user.changeRole(newRole);
        return user;
    }
}