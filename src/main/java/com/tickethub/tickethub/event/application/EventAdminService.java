package com.tickethub.tickethub.event.application;

import com.tickethub.tickethub.event.domain.Event;
import com.tickethub.tickethub.event.domain.EventCategory;
import com.tickethub.tickethub.event.domain.Slug;
import com.tickethub.tickethub.event.infrastructure.EventRepository;
import com.tickethub.tickethub.shared.error.ApiException;
import com.tickethub.tickethub.shared.security.CurrentUser;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.UUID;

@Service
public class EventAdminService {

    private final EventRepository eventRepository;

    public EventAdminService(EventRepository eventRepository) {
        this.eventRepository = eventRepository;
    }

    @Transactional
    public EventDetail create(CurrentUser actor, String title, EventCategory category,
            String description, String bannerUrl) {
        Event event = Event.create(actor.id(), title, generateUniqueSlug(title), category, description, bannerUrl);
        return EventDetail.from(eventRepository.save(event));
    }

    @Transactional
    public EventDetail update(CurrentUser actor, Long eventId, String title, EventCategory category,
            String description, String bannerUrl) {
        Event event = loadOwnedEvent(actor, eventId);
        event.updateInfo(title, category, description, bannerUrl);
        return EventDetail.from(event);
    }

    @Transactional
    public EventDetail addShow(CurrentUser actor, Long eventId, String venueName, String venueAddress,
            Instant startsAt, Instant endsAt) {
        Event event = loadOwnedEvent(actor, eventId);
        event.addShow(venueName, venueAddress, startsAt, endsAt);
        eventRepository.flush();
        return EventDetail.from(event);
    }

    @Transactional
    public EventDetail publish(CurrentUser actor, Long eventId) {
        Event event = loadOwnedEvent(actor, eventId);
        event.publish();
        return EventDetail.from(event);
    }

    @Transactional
    public EventDetail cancel(CurrentUser actor, Long eventId) {
        Event event = loadOwnedEvent(actor, eventId);
        event.cancel();
        return EventDetail.from(event);
    }

    private Event loadOwnedEvent(CurrentUser actor, Long eventId) {
        Event event = eventRepository.findById(eventId)
                .orElseThrow(() -> ApiException.notFound("EVENT_NOT_FOUND", "Không tìm thấy sự kiện"));
        if (!actor.isAdmin() && !event.isOwnedBy(actor.id())) {
            throw ApiException.forbidden("NOT_EVENT_OWNER", "Bạn không phải ban tổ chức của sự kiện này");
        }
        return event;
    }

    private String generateUniqueSlug(String title) {
        String base = Slug.from(title);
        if (base.isEmpty()) {
            base = "su-kien";
        }
        if (base.length() > 200) {
            base = base.substring(0, 200);
        }
        String slug = base;
        while (eventRepository.existsBySlug(slug)) {
            slug = base + "-" + UUID.randomUUID().toString().substring(0, 6);
        }
        return slug;
    }
}