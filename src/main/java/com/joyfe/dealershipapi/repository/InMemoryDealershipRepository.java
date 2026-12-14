// Guarda los concesionarios en memoria y genera sus identificadores.
package com.joyfe.dealershipapi.repository;

import com.joyfe.dealershipapi.model.Dealership;
import org.springframework.stereotype.Repository;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class InMemoryDealershipRepository implements DealershipRepository {
    private final ConcurrentHashMap<Long, Dealership> items = new ConcurrentHashMap<>();
    private final AtomicLong lastId = new AtomicLong();

    // Genera un ID nuevo aunque se hayan borrado registros.
    @Override public Long nextId() { return lastId.incrementAndGet(); }

    @Override
    public Dealership save(Dealership item) {
        items.put(item.id(), item);
        return item;
    }

    @Override public Optional<Dealership> findById(Long id) {
        return Optional.ofNullable(items.get(id));
    }

    @Override public List<Dealership> findAll() {
        return items.values().stream().sorted(Comparator.comparing(Dealership::id)).toList();
    }

    @Override public boolean deleteById(Long id) { return items.remove(id) != null; }
    @Override public int count() { return items.size(); }
}
