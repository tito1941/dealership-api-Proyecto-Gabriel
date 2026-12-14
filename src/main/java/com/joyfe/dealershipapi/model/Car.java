package com.joyfe.dealershipapi.model;

public record Car(Long id, String model, double price, FuelType fuelType, Long dealershipId) { }
