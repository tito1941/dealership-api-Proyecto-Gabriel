package com.joyfe.dealershipapi.dto;

import com.joyfe.dealershipapi.model.FuelType;

// Datos que devuelve la API.
public record CarResponse(Long id, String model, double price, FuelType fuelType, Long dealershipId, String dealershipName) { }
