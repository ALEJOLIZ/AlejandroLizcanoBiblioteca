package com.AlejandroLizcanoBiblioteca.modelo.Excepciones;

public class ObjetoNoPrestableException extends RuntimeException {
    public ObjetoNoPrestableException(String message) {
        super(message);
    }
}
