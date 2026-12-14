// Aplica las reglas de negocio antes de consultar o guardar.
package com.joyfe.dealershipapi.service;

import com.joyfe.dealershipapi.dto.DealershipRequest;
import com.joyfe.dealershipapi.dto.DealershipResponse;
import com.joyfe.dealershipapi.exception.DealershipHasCarsException;
import com.joyfe.dealershipapi.exception.DealershipNameTakenException;
import com.joyfe.dealershipapi.exception.DealershipNotFoundException;
import com.joyfe.dealershipapi.exception.InvalidDataException;
import com.joyfe.dealershipapi.mapper.DealershipMapper;
import com.joyfe.dealershipapi.model.Dealership;
import com.joyfe.dealershipapi.repository.CarRepository;
import com.joyfe.dealershipapi.repository.DealershipRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DealershipService {
    private final DealershipRepository dealerships;
    private final CarRepository cars;
    private final DealershipMapper mapper;

    public DealershipService(DealershipRepository dealerships, CarRepository cars, DealershipMapper mapper) {
        this.dealerships = dealerships;
        this.cars = cars;
        this.mapper = mapper;
    }

    public List<DealershipResponse> findAll() {
        return dealerships.findAll().stream().map(mapper::toResponse).toList();
    }

    public DealershipResponse findById(Long id) {
        return mapper.toResponse(requireDealership(id));
    }

    // Comprueba el nombre y pide al repositorio un ID nuevo.
    public DealershipResponse create(DealershipRequest request) {
        checkName(request.name(), null);
        return mapper.toResponse(dealerships.save(mapper.toModel(dealerships.nextId(), request)));
    }

    // Conserva el ID del concesionario que se está editando.
    public DealershipResponse replace(Long id, DealershipRequest request) {
        requireDealership(id);
        checkName(request.name(), id);
        return mapper.toResponse(dealerships.save(mapper.toModel(id, request)));
    }

    // No permite borrar el concesionario si aún tiene coches.
    public void delete(Long id) {
        requireDealership(id);
        if (!cars.findByDealershipId(id).isEmpty()) {
            throw new DealershipHasCarsException(id);
        }
        dealerships.deleteById(id);
    }

    private Dealership requireDealership(Long id) {
        return dealerships.findById(id).orElseThrow(() -> new DealershipNotFoundException(id));
    }

    // En un PUT el mismo concesionario puede conservar su nombre.
    private void checkName(String name, Long currentId) {
        if (name == null || name.isBlank()) {
            throw new InvalidDataException("El nombre del concesionario es obligatorio.");
        }

        boolean duplicate = dealerships.findAll().stream()
                .anyMatch(item -> !item.id().equals(currentId) && item.name().equalsIgnoreCase(name.trim()));
        if (duplicate) {
            throw new DealershipNameTakenException(name.trim());
        }
    }
}
