// Datos públicos del concesionario, incluido su ID.
package com.joyfe.dealershipapi.dto;

import com.joyfe.dealershipapi.model.DealershipType;

// Datos que devuelve la API.
public record DealershipResponse(Long id, String name, String city, int foundedYear, DealershipType type, boolean active) { }
