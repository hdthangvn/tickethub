package com.tickethub.tickethub.event.domain;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "event_shows")
public class EventShow {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "event_id", nullable = false)
    private Event event;

    @Column(name = "venue_name", nullable = false)
    private String venueName;

    @Column(name = "venue_address", nullable = false, length = 500)
    private String venueAddress;

    @Column(name = "starts_at", nullable = false)
    private Instant startsAt;

    @Column(name = "ends_at", nullable = false)
    private Instant endsAt;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private ShowStatus status;

    protected EventShow() {
    }

    // Không có chữ public: chỉ class trong cùng package (tức là Event) mới gọi được
    EventShow(Event event, String venueName, String venueAddress, Instant startsAt, Instant endsAt) {
        this.event = event;
        this.venueName = venueName;
        this.venueAddress = venueAddress;
        this.startsAt = startsAt;
        this.endsAt = endsAt;
        this.status = ShowStatus.SCHEDULED;
    }

    public Long getId() {
        return id;
    }

    public String getVenueName() {
        return venueName;
    }

    public String getVenueAddress() {
        return venueAddress;
    }

    public Instant getStartsAt() {
        return startsAt;
    }

    public Instant getEndsAt() {
        return endsAt;
    }

    public ShowStatus getStatus() {
        return status;
    }
}