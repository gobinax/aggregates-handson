package org.saasovation;

import java.time.LocalDate;
import java.util.Objects;

public class Sprint {
    private String id;
    private String name;
    private String goals;
    private LocalDate startDate;
    private LocalDate endDate;

    public Sprint(String id, String name, String goals, LocalDate startDate, LocalDate endDate) {
        this.id = Objects.requireNonNull(id, "Sprint id cannot be null");
        this.name = Objects.requireNonNull(name, "Sprint name cannot be null");
        this.goals = goals;
        this.startDate = Objects.requireNonNull(startDate, "Start date cannot be null");
        this.endDate = Objects.requireNonNull(endDate, "End date cannot be null");
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getGoals() {
        return goals;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Sprint sprint = (Sprint) o;
        return Objects.equals(id, sprint.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
