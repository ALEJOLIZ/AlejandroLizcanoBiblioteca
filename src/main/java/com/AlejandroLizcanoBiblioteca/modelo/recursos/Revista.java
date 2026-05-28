package com.AlejandroLizcanoBiblioteca.modelo.recursos;

public class Revista extends RecursoBase{
    private int numeroEdicion;
    private String editorial;

    public Revista(int codigo, String titulo, int añoPublicacion, boolean disponibilidad, int numeroEdicion, String editorial) {
        super(codigo, titulo, añoPublicacion, disponibilidad);
        this.numeroEdicion = numeroEdicion;
        this.editorial = editorial;
        boolean prestable = true;
        if (anoPublicacion < 1923) {
            prestable = false;
        }
    }

    @Override
    public String toString() {
        return "Revista{" +
                "numeroEdicion=" + numeroEdicion +
                ", editorial='" + editorial + '\'' +
                '}';
    }

}
