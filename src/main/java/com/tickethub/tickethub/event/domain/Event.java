package com.tickethub.tickethub.event.domain;

import com.tickethub.tickethub.shared.error.ApiException;
import jakarta.persistence.*;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Entity
@Table(name = "events")
public class Event {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Chỉ lưu id, KHÔNG dùng @ManyToOne User: module event không được chạm vào
    // entity của module user
    @Column(name = "organizer_id", nullable = false, updatable = false)
    private Long organizerId;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false, unique = true, updatable = false)
    private String slug;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 50)
    private EventCategory category;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(name = "banner_url", length = 500)
    private String bannerUrl;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private EventStatus status;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @Column(name = "published_at")
    private Instant publishedAt;

    @OneToMany(mappedBy = "event", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("startsAt ASC")
    private List<EventShow> shows = new ArrayList<>();

    protected Event() {
    }

    public static Event create(Long organizerId, String title, String slug, EventCategory category,
            String description, String bannerUrl) {
        Event event = new Event();
        event.organizerId = organizerId;
        event.title = title.trim();
        event.slug = slug;
        event.category = category;
        event.description = description;
        event.bannerUrl = bannerUrl;
        event.status = EventStatus.DRAFT;
        event.createdAt = Instant.now();
        return event;
    }

    public void updateInfo(String title, EventCategory category, String description, String bannerUrl) {
        ensureEditable();
        this.title = title.trim();
        this.category = category;
        this.description = description;
        this.bannerUrl = bannerUrl;
    }

    public EventShow addShow(String venueName, String venueAddress, Instant startsAt, Instant endsAt) {
        ensureEditable();
        if (!endsAt.isAfter(startsAt)) {
            throw ApiException.badRequest("INVALID_SHOW_TIME", "Giờ kết thúc phải sau giờ bắt đầu");
        }
        if (startsAt.isBefore(Instant.now())) {
            throw ApiException.badRequest("SHOW_IN_PAST", "Không thể thêm suất diễn trong quá khứ");
        }
        EventShow show = new EventShow(this, venueName.trim(), venueAddress.trim(), startsAt, endsAt);
        shows.add(show);
        return show;
    }

    public void publish() {
        if (status != EventStatus.DRAFT) {
            throw ApiException.conflict("EVENT_NOT_DRAFT", "Chỉ công bố được sự kiện đang ở trạng thái nháp");
        }
        boolean hasScheduledShow = shows.stream().anyMatch(s -> s.getStatus() == ShowStatus.SCHEDULED);
        if (!hasScheduledShow) {
            throw ApiException.conflict("EVENT_HAS_NO_SHOW", "Sự kiện phải có ít nhất một suất diễn trước khi công bố");
        }
        this.status = EventStatus.PUBLISHED;
        this.publishedAt = Instant.now();
    }

    public void cancel() {
        if (status == EventStatus.ENDED || status == EventStatus.CANCELLED) {
            throw ApiException.conflict("EVENT_CANNOT_CANCEL", "Sự kiện đã kết thúc hoặc đã hủy");
        }
        this.status = EventStatus.CANCELLED;
    }

    public boolean isOwnedBy(Long userId) {
        return organizerId.equals(userId);
    }

    private void ensureEditable() {
        if (status == EventStatus.ENDED || status == EventStatus.CANCELLED) {
            throw ApiException.conflict("EVENT_NOT_EDITABLE", "Sự kiện đã kết thúc hoặc đã hủy, không thể sửa");
        }
    }

    public Long getId() {
        return id;
    }

    public Long getOrganizerId() {
        return organizerId;
    }

    public String getTitle() {
        return title;
    }

    public String getSlug() {
        return slug;
    }

    public EventCategory getCategory() {
        return category;
    }

    public String getDescription() {
        return description;
    }

    public String getBannerUrl() {
        return bannerUrl;
    }

    public EventStatus getStatus() {
        return status;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getPublishedAt() {
        return publishedAt;
    }

    public List<EventShow> getShows() {
        return Collections.unmodifiableList(shows);
    }
}