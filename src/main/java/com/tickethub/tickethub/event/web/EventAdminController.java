package com.tickethub.tickethub.event.web;

import com.tickethub.tickethub.event.application.EventAdminService;
import com.tickethub.tickethub.event.application.EventDetail;
import com.tickethub.tickethub.shared.security.CurrentUser;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Quản lý sự kiện", description = "Dành cho ORGANIZER và ADMIN")
@RestController
@RequestMapping("/api/admin/events")
@PreAuthorize("hasAnyRole('ORGANIZER', 'ADMIN')")
public class EventAdminController {

    private final EventAdminService eventAdminService;

    public EventAdminController(EventAdminService eventAdminService) {
        this.eventAdminService = eventAdminService;
    }

    @Operation(summary = "Tạo sự kiện mới (trạng thái nháp)")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public EventDetail create(@AuthenticationPrincipal Jwt jwt, @Valid @RequestBody EventRequest req) {
        return eventAdminService.create(CurrentUser.from(jwt), req.title(), req.category(),
                req.description(), req.bannerUrl());
    }

    @Operation(summary = "Sửa thông tin sự kiện")
    @PutMapping("/{id}")
    public EventDetail update(@AuthenticationPrincipal Jwt jwt, @PathVariable Long id,
            @Valid @RequestBody EventRequest req) {
        return eventAdminService.update(CurrentUser.from(jwt), id, req.title(), req.category(),
                req.description(), req.bannerUrl());
    }

    @Operation(summary = "Thêm suất diễn cho sự kiện")
    @PostMapping("/{id}/shows")
    @ResponseStatus(HttpStatus.CREATED)
    public EventDetail addShow(@AuthenticationPrincipal Jwt jwt, @PathVariable Long id,
            @Valid @RequestBody AddShowRequest req) {
        return eventAdminService.addShow(CurrentUser.from(jwt), id, req.venueName(), req.venueAddress(),
                req.startsAt().toInstant(), req.endsAt().toInstant());
    }

    @Operation(summary = "Công bố sự kiện (cần ít nhất 1 suất diễn)")
    @PostMapping("/{id}/publish")
    public EventDetail publish(@AuthenticationPrincipal Jwt jwt, @PathVariable Long id) {
        return eventAdminService.publish(CurrentUser.from(jwt), id);
    }

    @Operation(summary = "Hủy sự kiện")
    @PostMapping("/{id}/cancel")
    public EventDetail cancel(@AuthenticationPrincipal Jwt jwt, @PathVariable Long id) {
        return eventAdminService.cancel(CurrentUser.from(jwt), id);
    }
}