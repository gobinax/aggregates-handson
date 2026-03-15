package org.saasovation;

import java.util.Objects;

public class BacklogItem {
    private String id;
    private String story;
    private int businessPriority;
    private int storyPoints;

    public BacklogItem(String id, String story, int businessPriority, int storyPoints) {
        this.id = Objects.requireNonNull(id, "BacklogItem id cannot be null");
        this.story = Objects.requireNonNull(story, "Story cannot be null");
        this.businessPriority = businessPriority;
        this.storyPoints = storyPoints;
    }

    public String getId() {
        return id;
    }

    public String getStory() {
        return story;
    }

    public int getBusinessPriority() {
        return businessPriority;
    }

    public int getStoryPoints() {
        return storyPoints;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        BacklogItem that = (BacklogItem) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
