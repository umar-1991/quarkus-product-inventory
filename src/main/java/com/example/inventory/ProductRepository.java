package com.example.inventory;

import io.smallrye.mutiny.Multi;
import io.smallrye.mutiny.Uni;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/**
 * In-memory repository for Products.
 * Uses reactive types (Uni / Multi) so we can easily
 * switch to a real database later.
 */
public class ProductRepository {

    private final Map<Long, Product> store = new ConcurrentHashMap<>();
    private final AtomicLong seq = new AtomicLong(1);

    // Create product
    public Uni<Product> create(Product p) {
        long id = seq.getAndIncrement();
        p.setId(id);
        store.put(id, p);
        return Uni.createFrom().item(p);
    }

    // List all products
    public Multi<Product> listAll() {
        return Multi.createFrom().iterable(store.values());
    }

    // Find by ID
    public Uni<Product> findById(Long id) {
        return Uni.createFrom().item(store.get(id));
    }

    // Update existing product
    public Uni<Boolean> update(Long id, Product incoming) {
        return Uni.createFrom().item(() -> {
            Product existing = store.get(id);
            if (existing == null) return false;
            if (incoming.getName() != null) existing.setName(incoming.getName());
            if (incoming.getDescription() != null) existing.setDescription(incoming.getDescription());
            if (incoming.getStock() != null) existing.setStock(incoming.getStock());
            if (incoming.getPrice() != null) existing.setPrice(incoming.getPrice());
            if (incoming.getCurrency() != null) existing.setCurrency(incoming.getCurrency());
            return true;
        });
    }

    // Delete product
    public Uni<Boolean> delete(Long id) {
        return Uni.createFrom().item(store.remove(id) != null);
    }
}
