// Carga el catálogo de prueba al iniciar la API.
package com.joyfe.dealershipapi;

import com.joyfe.dealershipapi.dto.CarRequest;
import com.joyfe.dealershipapi.dto.DealershipRequest;
import com.joyfe.dealershipapi.model.DealershipType;
import com.joyfe.dealershipapi.model.FuelType;
import com.joyfe.dealershipapi.service.CarService;
import com.joyfe.dealershipapi.service.DealershipService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {
    private final DealershipService dealerships;
    private final CarService cars;

    public DataLoader(DealershipService dealerships, CarService cars) {
        this.dealerships = dealerships;
        this.cars = cars;
    }

    // Cinco concesionarios y ocho coches. El quinto se deja vacío para poder borrarlo en la demo.
    @Override
    public void run(String... args) {
        Long velilla = dealerships.create(new DealershipRequest("Motor Velilla", "Velilla de San Antonio", 2014, DealershipType.MIXED, true)).id();
        Long norte = dealerships.create(new DealershipRequest("Ruedas del Norte", "Alcobendas", 2008, DealershipType.USED, true)).id();
        Long centro = dealerships.create(new DealershipRequest("Centro Auto", "Madrid", 2019, DealershipType.NEW, true)).id();
        Long este = dealerships.create(new DealershipRequest("Motor del Este", "Alcalá de Henares", 2016, DealershipType.MIXED, true)).id();
        dealerships.create(new DealershipRequest("Auto Ribera", "Arganda del Rey", 2024, DealershipType.USED, false));

        cars.create(new CarRequest("Toyota Yaris", 17500, FuelType.HYBRID, velilla));
        cars.create(new CarRequest("SEAT Ibiza", 13500, FuelType.PETROL, velilla));
        cars.create(new CarRequest("Volkswagen Golf", 16200, FuelType.DIESEL, norte));
        cars.create(new CarRequest("Renault Clio", 12900, FuelType.PETROL, norte));
        cars.create(new CarRequest("Hyundai Kona", 26500, FuelType.ELECTRIC, centro));
        cars.create(new CarRequest("Toyota Corolla", 22800, FuelType.HYBRID, centro));
        cars.create(new CarRequest("Peugeot 308", 18400, FuelType.DIESEL, este));
        cars.create(new CarRequest("Fiat 500e", 19400, FuelType.ELECTRIC, este));
    }
}
