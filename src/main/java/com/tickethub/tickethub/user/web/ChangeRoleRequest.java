package com.tickethub.tickethub.user.web;

import com.tickethub.tickethub.user.domain.Role;
import jakarta.validation.constraints.NotNull;

public record ChangeRoleRequest(
        @NotNull(message = "Vai trò không được để trống") Role role) {
}