// Datos para crear o reemplazar un concesionario.
package com.joyfe.dealershipapi.dto;

import com.joyfe.dealershipapi.model.DealershipType;

// Datos que llegan del cliente, sin el ID propio.
public record DealershipRequest(String name, String city, int foundedYear, DealershipType type, boolean active) { }
