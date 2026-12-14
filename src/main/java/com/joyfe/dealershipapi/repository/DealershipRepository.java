// Define cómo se guardan y recuperan los datos.
package com.joyfe.dealershipapi.repository;

import com.joyfe.dealershipapi.model.Dealership;

public interface DealershipRepository extends Repository<Dealership, Long> {
    Long nextId();
}
