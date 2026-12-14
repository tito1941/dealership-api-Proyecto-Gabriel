// Asocia un error de la aplicación con su código HTTP.
package com.joyfe.dealershipapi.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.CONFLICT)
public class DealershipNameTakenException extends RuntimeException {
    public DealershipNameTakenException(String name) {
        super("Ya existe un concesionario con el nombre " + name + ".");
    }
}
