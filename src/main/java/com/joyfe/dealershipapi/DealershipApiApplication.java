// Arranca Spring Boot y carga los componentes de la API.
package com.joyfe.dealershipapi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DealershipApiApplication {
    public static void main(String[] args) {
        SpringApplication.run(DealershipApiApplication.class, args);
    }
}
