package org.saasovation;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class BacklogItemTest {

    @Test
    public void one_user_change_a_product() {
        // given
        // a product
        ProductId productId = ProductId.generate();
        TenantId tenantId = TenantId.generate();
        Product product = new Product(productId, tenantId, "My Product", "A great product");

        // Initial version should be 1
        assertThat(product.getVersion()).isEqualTo(1);
        assertThat(product.getBacklogItems()).hasSize(0);

        // when
        // Bill plans a new BacklogItem
        product.planBacklogItem("As a user, I want to login", 5, 8);

        // then
        assertThat(product.getVersion()).isEqualTo(2);
        assertThat(product.getBacklogItems()).hasSize(1);
        BacklogItem addedItem = product.getBacklogItems().iterator().next();
        assertThat(addedItem.getStory()).isEqualTo("As a user, I want to login");
        assertThat(addedItem.getBusinessPriority()).isEqualTo(5);
        assertThat(addedItem.getStoryPoints()).isEqualTo(8);
    }

    @Test
    public void two_users_change_a_product() {
        // given
        // a product
        ProductId productId = ProductId.generate();
        TenantId tenantId = TenantId.generate();
        Product product = new Product(productId, tenantId, "My Product", "A great product");

        // Simulate two users loading the same product at version 1
        int billVersion = product.getVersion(); // Bill loads product at version 1
        int joeVersion = product.getVersion();  // Joe loads product at version 1

        assertThat(billVersion).isEqualTo(1);
        assertThat(joeVersion).isEqualTo(1);

        // when
        // Bill plans a new BacklogItem
        product.planBacklogItem("As a user, I want to login", 5, 8);

        // Product version is now 2 after Bill's change
        assertThat(product.getVersion()).isEqualTo(2);

        // Joe tries to schedule a new Release with the old version (1)
        // This should fail due to concurrency issues

        // then
        // it fails due to concurrency issues
        assertThatThrownBy(() -> {
            product.checkVersion(joeVersion); // Joe's version is stale
            product.scheduleRelease("Release 1.0", LocalDate.of(2026, 6, 1));
        })
                .isInstanceOf(ConcurrencyException.class)
                .hasMessageContaining("version mismatch");
    }

}