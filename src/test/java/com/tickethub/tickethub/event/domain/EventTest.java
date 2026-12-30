package com.tickethub.tickethub.event.domain;

import com.tickethub.tickethub.shared.error.ApiException;
import org.junit.jupiter.api.Test;
import java.time.Duration;
import java.time.Instant;
import static org.junit.jupiter.api.Assertions.*;

class EventTest {

    private Event newDraft() {
        return Event.create(1L, "Đêm nhạc", "dem-nhac", EventCategory.MUSIC, null, null);
    }

    private Instant nextWeek() {
        return Instant.now().plus(Duration.ofDays(7));
    }

    @Test
    void khongTheCongBoKhiChuaCoSuatDien() {
        Event event = newDraft();
        ApiException ex = assertThrows(ApiException.class, event::publish);
        assertEquals("EVENT_HAS_NO_SHOW", ex.getCode());
    }

    @Test
    void congBoThanhCongKhiCoSuatDien() {
        Event event = newDraft();
        event.addShow("Nhà hát Lớn", "1 Tràng Tiền, Hà Nội", nextWeek(), nextWeek().plus(Duration.ofHours(2)));
        event.publish();
        assertEquals(EventStatus.PUBLISHED, event.getStatus());
        assertNotNull(event.getPublishedAt());
    }

    @Test
    void khongTheCongBoHaiLan() {
        Event event = newDraft();
        event.addShow("Nhà hát Lớn", "1 Tràng Tiền, Hà Nội", nextWeek(), nextWeek().plus(Duration.ofHours(2)));
        event.publish();
        ApiException ex = assertThrows(ApiException.class, event::publish);
        assertEquals("EVENT_NOT_DRAFT", ex.getCode());
    }

    @Test
    void gioKetThucPhaiSauGioBatDau() {
        Event event = newDraft();
        Instant start = nextWeek();
        ApiException ex = assertThrows(ApiException.class,
                () -> event.addShow("A", "B", start, start.minus(Duration.ofHours(1))));
        assertEquals("INVALID_SHOW_TIME", ex.getCode());
    }

    @Test
    void khongTheSuaSuKienDaHuy() {
        Event event = newDraft();
        event.cancel();
        assertThrows(ApiException.class,
                () -> event.updateInfo("Tên mới", EventCategory.MUSIC, null, null));
    }
}