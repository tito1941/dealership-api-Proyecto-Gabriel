// Define cómo se guardan y recuperan los datos.
package com.joyfe.dealershipapi.repository;

import java.util.List;
import java.util.Optional;

// Contrato de operaciones común a los dos repositorios.
public interface Repository<T, ID> {

    T save(T item);

    Optional<T> findById(ID id);

    List<T> findAll();

    boolean deleteById(ID id);

    int count();
}
