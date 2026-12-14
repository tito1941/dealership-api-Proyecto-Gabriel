// Asocia un error de la aplicación con su código HTTP.
package com.joyfe.dealershipapi.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.CONFLICT)
public class DealershipHasCarsException extends RuntimeException {
    public DealershipHasCarsException(Long id) {
        super("No se puede borrar el concesionario " + id + " porque todavía tiene coches.");
    }
}
