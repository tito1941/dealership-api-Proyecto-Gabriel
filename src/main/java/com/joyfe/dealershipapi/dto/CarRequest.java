// Datos de alta de un coche, incluido el ID de su concesionario.
package com.joyfe.dealershipapi.dto;

import com.joyfe.dealershipapi.model.FuelType;

// Datos que llegan del cliente, sin el ID propio.
public record CarRequest(String model, double price, FuelType fuelType, Long dealershipId) { }
