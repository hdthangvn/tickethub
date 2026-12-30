package com.tickethub.tickethub.event.application;

import com.tickethub.tickethub.event.domain.Event;
import com.tickethub.tickethub.event.domain.EventShow;
import java.time.Instant;
import java.util.List;

public record EventDetail(
        Long id, Long organizerId, String title, String slug, String category,
        String description, String bannerUrl, String status, Instant publishedAt,
        List<ShowDetail> shows) {
    public record ShowDetail(Long id, String venueName, String venueAddress,
            Instant startsAt, Instant endsAt, String status) {
        static ShowDetail from(EventShow s) {
            return new ShowDetail(s.getId(), s.getVenueName(), s.getVenueAddress(),
                    s.getStartsAt(), s.getEndsAt(), s.getStatus().name());
        }
    }

    public static EventDetail from(Event e) {
        return new EventDetail(e.getId(), e.getOrganizerId(), e.getTitle(), e.getSlug(),
                e.getCategory().name(), e.getDescription(), e.getBannerUrl(), e.getStatus().name(),
                e.getPublishedAt(), e.getShows().stream().map(ShowDetail::from).toList());
    }
}