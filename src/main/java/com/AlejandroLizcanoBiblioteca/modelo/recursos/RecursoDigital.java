package com.AlejandroLizcanoBiblioteca.modelo.recursos;

public class RecursoDigital extends RecursoBase{
    private String url;

    public RecursoDigital(int codigo, String titulo, int añoPublicacion, boolean disponibilidad, String url) {
        super(codigo, titulo, añoPublicacion, disponibilidad);
        this.url = url;
    }

    @Override
    public String toString() {
        return "RecursoDigital{" +
                "url='" + url + '\'' +
                '}';
    }

}
