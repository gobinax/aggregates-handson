package org.saasovation;

import java.util.Objects;
import java.util.UUID;

public record ProductId(String id) {

    public ProductId(String id) {
        this.id = Objects.requireNonNull(id, "ProductId cannot be null");
    }

    public static ProductId generate() {
        return new ProductId(UUID.randomUUID().toString());
    }

}
