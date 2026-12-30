package com.tickethub.tickethub.event.web;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.OffsetDateTime;

public record AddShowRequest(
        @NotBlank(message = "Tên địa điểm không được để trống") @Size(max = 255) String venueName,
        @NotBlank(message = "Địa chỉ không được để trống") @Size(max = 500) String venueAddress,
        @NotNull(message = "Giờ bắt đầu không được để trống") OffsetDateTime startsAt,
        @NotNull(message = "Giờ kết thúc không được để trống") OffsetDateTime endsAt) {
}