package com.javiersillo.bookcatalogapi.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

// 1. Anotación clave: Le dice a Spring que si esta excepción se lanza,
// debe devolver automáticamente un código HTTP 404 NOT FOUND.
@ResponseStatus(HttpStatus.NOT_FOUND)
public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String resourceName, Long id) {
        super(String.format("No se encontró el %s con el ID: %d", resourceName, id));
    }
}