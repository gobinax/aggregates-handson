package org.saasovation;

import java.util.Objects;
import java.util.UUID;

public record TenantId(String id) {

    public TenantId(String id) {
        this.id = Objects.requireNonNull(id, "TenantId cannot be null");
    }

    public static TenantId generate() {
        return new TenantId(UUID.randomUUID().toString());
    }

}