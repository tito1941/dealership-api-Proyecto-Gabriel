// Aplica las reglas de negocio antes de consultar o guardar.
package com.joyfe.dealershipapi.service;

import com.joyfe.dealershipapi.dto.CarRequest;
import com.joyfe.dealershipapi.dto.CarResponse;
import com.joyfe.dealershipapi.exception.CarNotFoundException;
import com.joyfe.dealershipapi.exception.DealershipNotFoundException;
import com.joyfe.dealershipapi.exception.InvalidCarPriceException;
import com.joyfe.dealershipapi.exception.InvalidDataException;
import com.joyfe.dealershipapi.mapper.CarMapper;
import com.joyfe.dealershipapi.model.Car;
import com.joyfe.dealershipapi.model.Dealership;
import com.joyfe.dealershipapi.model.FuelType;
import com.joyfe.dealershipapi.repository.CarRepository;
import com.joyfe.dealershipapi.repository.DealershipRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CarService {
    private final CarRepository cars;
    private final DealershipRepository dealerships;
    private final CarMapper mapper;

    public CarService(CarRepository cars, DealershipRepository dealerships, CarMapper mapper) {
        this.cars = cars;
        this.dealerships = dealerships;
        this.mapper = mapper;
    }

    // Si no se indica combustible, devuelve todos los coches.
    public List<CarResponse> findAll(FuelType fuelType) {
        return cars.findAll().stream()
                .filter(car -> fuelType == null || car.fuelType() == fuelType)
                .map(this::toResponse)
                .toList();
    }

    // Comprueba el concesionario antes de buscar sus coches.
    public List<CarResponse> findByDealership(Long dealershipId) {
        Dealership dealership = requireDealership(dealershipId);
        return cars.findByDealershipId(dealershipId).stream()
                .map(car -> mapper.toResponse(car, dealership.name()))
                .toList();
    }

    public CarResponse findById(Long id) {
        return toResponse(requireCar(id));
    }

    // Comprueba la relación y el precio antes de guardar nada.
    public CarResponse create(CarRequest request) {
        if (request.dealershipId() == null) {
            throw new InvalidDataException("El ID del concesionario es obligatorio.");
        }
        Dealership dealership = requireDealership(request.dealershipId());
        if (!Double.isFinite(request.price()) || request.price() <= 0) {
            throw new InvalidCarPriceException();
        }
        if (request.model() == null || request.model().isBlank() || request.fuelType() == null) {
            throw new InvalidDataException("El modelo y el tipo de combustible son obligatorios.");
        }
        Car saved = cars.save(mapper.toModel(cars.nextId(), request));
        return mapper.toResponse(saved, dealership.name());
    }

    // Comprueba que el coche existe antes de borrarlo.
    public void delete(Long id) {
        requireCar(id);
        cars.deleteById(id);
    }

    private Car requireCar(Long id) {
        return cars.findById(id).orElseThrow(() -> new CarNotFoundException(id));
    }

    private Dealership requireDealership(Long id) {
        return dealerships.findById(id).orElseThrow(() -> new DealershipNotFoundException(id));
    }

    // Busca el nombre del concesionario para completar la respuesta.
    private CarResponse toResponse(Car car) {
        return mapper.toResponse(car, requireDealership(car.dealershipId()).name());
    }
}
