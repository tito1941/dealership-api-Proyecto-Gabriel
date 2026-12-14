// Recibe las peticiones HTTP y delega en el servicio.
package com.joyfe.dealershipapi.controller;

import com.joyfe.dealershipapi.dto.CarResponse;
import com.joyfe.dealershipapi.dto.DealershipRequest;
import com.joyfe.dealershipapi.dto.DealershipResponse;
import com.joyfe.dealershipapi.service.CarService;
import com.joyfe.dealershipapi.service.DealershipService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/v1/dealerships")
public class DealershipController {
    private final DealershipService dealershipService;
    private final CarService carService;

    public DealershipController(DealershipService dealershipService, CarService carService) {
        this.dealershipService = dealershipService;
        this.carService = carService;
    }

    // Lista todos los concesionarios.
    @GetMapping
    public List<DealershipResponse> findAll() {
        return dealershipService.findAll();
    }

    @GetMapping("/{id}")
    public DealershipResponse findById(@PathVariable Long id) {
        return dealershipService.findById(id);
    }

    // Devuelve 201 y señala dónde consultar el recurso recién creado.
    @PostMapping
    public ResponseEntity<DealershipResponse> create(@RequestBody DealershipRequest request) {
        DealershipResponse created = dealershipService.create(request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}").buildAndExpand(created.id()).toUri();
        return ResponseEntity.created(location).body(created);
    }

    // Reemplaza los datos sin cambiar el ID.
    @PutMapping("/{id}")
    public DealershipResponse replace(@PathVariable Long id, @RequestBody DealershipRequest request) {
        return dealershipService.replace(id, request);
    }

    // Pide el borrado del concesionario.
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        dealershipService.delete(id);
    }

    // Lista los coches del concesionario indicado.
    @GetMapping("/{id}/cars")
    public List<CarResponse> findCars(@PathVariable Long id) {
        return carService.findByDealership(id);
    }
}
