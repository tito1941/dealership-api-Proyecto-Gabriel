// Asocia un error de la aplicación con su código HTTP.
package com.joyfe.dealershipapi.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class CarNotFoundException extends RuntimeException {
    public CarNotFoundException(Long id) {
        super("No existe el coche con ID " + id + ".");
    }
}
