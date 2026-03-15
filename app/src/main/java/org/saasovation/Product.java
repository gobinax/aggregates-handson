package org.saasovation;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;

public class Product {
    private String name;
    private String description;
    private ProductId productId;
    private TenantId tenantId;

    private Set<BacklogItem> backlogItems;
    private Set<Release> releases;
    private Set<Sprint> sprints;

    // Version pour l'optimistic locking (simulation)
    private int version;

    public Product(ProductId productId, TenantId tenantId, String name, String description) {
        this.productId = Objects.requireNonNull(productId, "ProductId cannot be null");
        this.tenantId = Objects.requireNonNull(tenantId, "TenantId cannot be null");
        this.name = Objects.requireNonNull(name, "Product name cannot be null");
        this.description = description;
        this.backlogItems = new HashSet<>();
        this.releases = new HashSet<>();
        this.sprints = new HashSet<>();
        this.version = 1;
    }

    // Méthode métier : planifier un nouveau BacklogItem
    public void planBacklogItem(String story, int businessPriority, int storyPoints) {
        BacklogItem item = new BacklogItem(
            UUID.randomUUID().toString(),
            story,
            businessPriority,
            storyPoints
        );
        this.backlogItems.add(item);
        incrementVersion();
    }

    // Méthode métier : planifier une nouvelle Release
    public void scheduleRelease(String name, LocalDate scheduledDate) {
        Release release = new Release(
            UUID.randomUUID().toString(),
            name,
            scheduledDate
        );
        this.releases.add(release);
        incrementVersion();
    }

    // Méthode métier : planifier un nouveau Sprint
    public void scheduleSprint(String name, String goals, LocalDate startDate, LocalDate endDate) {
        Sprint sprint = new Sprint(
            UUID.randomUUID().toString(),
            name,
            goals,
            startDate,
            endDate
        );
        this.sprints.add(sprint);
        incrementVersion();
    }

    private void incrementVersion() {
        this.version++;
    }

    // Getters
    public ProductId getProductId() {
        return productId;
    }

    public TenantId getTenantId() {
        return tenantId;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public Set<BacklogItem> getBacklogItems() {
        return new HashSet<>(backlogItems);
    }

    public Set<Release> getReleases() {
        return new HashSet<>(releases);
    }

    public Set<Sprint> getSprints() {
        return new HashSet<>(sprints);
    }

    public int getVersion() {
        return version;
    }

    // Pour simuler une vérification de version (optimistic locking)
    public void checkVersion(int expectedVersion) {
        if (this.version != expectedVersion) {
            throw new ConcurrencyException(
                "Product version mismatch. Expected: " + expectedVersion + ", but was: " + this.version
            );
        }
    }
}
