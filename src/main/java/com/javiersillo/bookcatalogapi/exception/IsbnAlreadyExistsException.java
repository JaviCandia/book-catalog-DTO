package com.javiersillo.bookcatalogapi.exception;

// Simplemente extiende de RuntimeException y le pasamos el mensaje al constructor
public class IsbnAlreadyExistsException extends RuntimeException {

    public IsbnAlreadyExistsException(String isbn) {
        super("El libro con ISBN " + isbn + " ya existe en el catálogo.");
    }
}