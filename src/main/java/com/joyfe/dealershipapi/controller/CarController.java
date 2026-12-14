package com.joyfe.dealershipapi.controller;

import com.joyfe.dealershipapi.dto.CarRequest;
import com.joyfe.dealershipapi.dto.CarResponse;
import com.joyfe.dealershipapi.model.FuelType;
import com.joyfe.dealershipapi.service.CarService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/v1/cars")
public class CarController {
    private final CarService carService;

    public CarController(CarService carService) {
        this.carService = carService;
    }

    @GetMapping
    public List<CarResponse> findAll(@RequestParam(required = false) FuelType fuelType) {
        return carService.findAll(fuelType);
    }

    @GetMapping("/{id}")
    public CarResponse findById(@PathVariable Long id) {
        return carService.findById(id);
    }

    @PostMapping
    public ResponseEntity<CarResponse> create(@RequestBody CarRequest request) {
        CarResponse created = carService.create(request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}").buildAndExpand(created.id()).toUri();
        return ResponseEntity.created(location).body(created);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        carService.delete(id);
    }
}
