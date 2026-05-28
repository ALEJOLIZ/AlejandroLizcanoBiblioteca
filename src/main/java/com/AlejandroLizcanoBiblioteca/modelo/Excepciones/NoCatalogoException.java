package com.AlejandroLizcanoBiblioteca.modelo.Excepciones;

public class NoCatalogoException extends RuntimeException {
    public NoCatalogoException(String message) {
        super(message);
    }
}
