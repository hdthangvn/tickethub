package com.tickethub.tickethub.event.domain;

public enum EventStatus {
    DRAFT, // đang soạn, khách chưa thấy
    PUBLISHED, // đã công bố, khách xem được
    ENDED, // đã diễn xong
    CANCELLED // đã hủy
}