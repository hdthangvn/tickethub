package com.tickethub.tickethub.event.web;

import com.tickethub.tickethub.event.domain.EventCategory;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record EventRequest(
        @NotBlank(message = "Tên sự kiện không được để trống") @Size(max = 255) String title,

        @NotNull(message = "Danh mục không được để trống") EventCategory category,

        @Size(max = 10000) String description,

        @Size(max = 500) String bannerUrl) {
}