// Guarda los coches en memoria y genera sus identificadores.
package com.joyfe.dealershipapi.repository;

import com.joyfe.dealershipapi.model.Car;
import org.springframework.stereotype.Repository;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class InMemoryCarRepository implements CarRepository {
    private final ConcurrentHashMap<Long, Car> items = new ConcurrentHashMap<>();
    private final AtomicLong lastId = new AtomicLong();

    // Genera un ID nuevo aunque se hayan borrado registros.
    @Override public Long nextId() { return lastId.incrementAndGet(); }

    @Override
    public Car save(Car item) {
        items.put(item.id(), item);
        return item;
    }

    @Override public Optional<Car> findById(Long id) {
        return Optional.ofNullable(items.get(id));
    }

    @Override public List<Car> findAll() {
        return items.values().stream().sorted(Comparator.comparing(Car::id)).toList();
    }

    @Override public boolean deleteById(Long id) { return items.remove(id) != null; }
    @Override public int count() { return items.size(); }

    @Override
    public List<Car> findByDealershipId(Long dealershipId) {
        return findAll().stream().filter(car -> car.dealershipId().equals(dealershipId)).toList();
    }
}
