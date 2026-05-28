package com.AlejandroLizcanoBiblioteca.modelo.recursos;

import java.util.Objects;

public abstract class RecursoBase {
    private int codigo;
    private String titulo;
    private int añoPublicacion;
    private boolean disponibilidad;

    public RecursoBase (int codigo, String titulo, int añoPublicacion, boolean disponibilidad){
        this.codigo = codigo;
        this.titulo = titulo;
        this.añoPublicacion = añoPublicacion;
        this.disponibilidad = disponibilidad;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        RecursoBase that = (RecursoBase) o;
        return codigo == that.codigo && añoPublicacion == that.añoPublicacion && disponibilidad == that.disponibilidad && Objects.equals(titulo, that.titulo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(codigo, titulo, añoPublicacion, disponibilidad);
    }

    @Override
    public String toString() {
        return "RecursoBase{" +
                "codigo=" + codigo +
                ", titulo='" + titulo + '\'' +
                ", añoPublicacion=" + añoPublicacion +
                ", disponibilidad=" + disponibilidad +
                '}';
    }
}
