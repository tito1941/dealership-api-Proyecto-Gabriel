package com.joyfe.dealershipapi.model;

public record Dealership(Long id, String name, String city, int foundedYear, DealershipType type, boolean active) { }
