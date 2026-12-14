// Convierte entre el modelo y los DTOs.
package com.joyfe.dealershipapi.mapper;

import com.joyfe.dealershipapi.dto.CarRequest;
import com.joyfe.dealershipapi.dto.CarResponse;
import com.joyfe.dealershipapi.model.Car;
import org.springframework.stereotype.Component;

@Component
public class CarMapper {
    public Car toModel(Long id, CarRequest request) {
        return new Car(id, request.model().trim(), request.price(), request.fuelType(), request.dealershipId());
    }

    // El nombre del concesionario se incluye en el DTO, no se duplica en el coche.
    public CarResponse toResponse(Car car, String dealershipName) {
        return new CarResponse(car.id(), car.model(), car.price(), car.fuelType(),
                car.dealershipId(), dealershipName);
    }
}
