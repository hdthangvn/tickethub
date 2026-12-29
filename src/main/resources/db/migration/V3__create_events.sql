CREATE TABLE events (
    id           BIGSERIAL    PRIMARY KEY,
    organizer_id BIGINT       NOT NULL REFERENCES users(id),
    title        VARCHAR(255) NOT NULL,
    slug         VARCHAR(255) NOT NULL UNIQUE,
    category     VARCHAR(50)  NOT NULL,
    description  TEXT,
    banner_url   VARCHAR(500),
    status       VARCHAR(20)  NOT NULL DEFAULT 'DRAFT',
    created_at   TIMESTAMPTZ  NOT NULL DEFAULT now(),
    published_at TIMESTAMPTZ,
    CONSTRAINT chk_events_status CHECK (status IN ('DRAFT', 'PUBLISHED', 'ENDED', 'CANCELLED'))
);

CREATE TABLE event_shows (
    id            BIGSERIAL    PRIMARY KEY,
    event_id      BIGINT       NOT NULL REFERENCES events(id),
    venue_name    VARCHAR(255) NOT NULL,
    venue_address VARCHAR(500) NOT NULL,
    starts_at     TIMESTAMPTZ  NOT NULL,
    ends_at       TIMESTAMPTZ  NOT NULL,
    status        VARCHAR(20)  NOT NULL DEFAULT 'SCHEDULED',
    CONSTRAINT chk_shows_status CHECK (status IN ('SCHEDULED', 'CANCELLED')),
    CONSTRAINT chk_shows_time CHECK (ends_at > starts_at)
);

CREATE INDEX idx_events_status_published ON events (status, published_at DESC);
CREATE INDEX idx_event_shows_event ON event_shows (event_id);