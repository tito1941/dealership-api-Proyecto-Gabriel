// Asocia un error de la aplicación con su código HTTP.
package com.joyfe.dealershipapi.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class InvalidCarPriceException extends RuntimeException {
    public InvalidCarPriceException() {
        super("El precio del coche debe ser mayor que cero.");
    }
}
