package org.example.domain.shared;

import java.time.Instant;

public interface Timestampable {
    Timestamps getTimestamps();

    default Instant getCreatedAt() {
        return getTimestamps().getCreatedAt();
    }

    default Instant getUpdatedAt() {
        return getTimestamps().getUpdatedAt();
    }
}
