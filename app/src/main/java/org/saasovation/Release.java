package org.saasovation;

import java.time.LocalDate;
import java.util.Objects;

public class Release {
    private String id;
    private String name;
    private LocalDate scheduledDate;

    public Release(String id, String name, LocalDate scheduledDate) {
        this.id = Objects.requireNonNull(id, "Release id cannot be null");
        this.name = Objects.requireNonNull(name, "Release name cannot be null");
        this.scheduledDate = Objects.requireNonNull(scheduledDate, "Scheduled date cannot be null");
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public LocalDate getScheduledDate() {
        return scheduledDate;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Release release = (Release) o;
        return Objects.equals(id, release.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
