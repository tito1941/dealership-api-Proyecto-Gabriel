// Convierte entre el modelo y los DTOs.
package com.joyfe.dealershipapi.mapper;

import com.joyfe.dealershipapi.dto.DealershipRequest;
import com.joyfe.dealershipapi.dto.DealershipResponse;
import com.joyfe.dealershipapi.model.Dealership;
import org.springframework.stereotype.Component;

@Component
public class DealershipMapper {
    public Dealership toModel(Long id, DealershipRequest request) {
        return new Dealership(id, request.name().trim(), request.city(), request.foundedYear(),
                request.type(), request.active());
    }

    public DealershipResponse toResponse(Dealership dealership) {
        return new DealershipResponse(dealership.id(), dealership.name(), dealership.city(),
                dealership.foundedYear(), dealership.type(), dealership.active());
    }
}
