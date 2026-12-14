// Define cómo se guardan y recuperan los datos.
package com.joyfe.dealershipapi.repository;

import com.joyfe.dealershipapi.model.Car;
import java.util.List;

public interface CarRepository extends Repository<Car, Long> {
    Long nextId();
    List<Car> findByDealershipId(Long dealershipId);
}
