package com.AlejandroLizcanoBiblioteca.modelo.recursos;

import java.util.Objects;

public abstract class RecursoBase {
    private int codigo;
    private String titulo;
    protected int anoPublicacion;
    private boolean disponibilidad;

    public RecursoBase (int codigo, String titulo, int anoPublicacion, boolean disponibilidad) {
        this.codigo = codigo;
        this.titulo = titulo;
        this.anoPublicacion = anoPublicacion;
        this.disponibilidad = disponibilidad;

    }



    public int getCodigo() {
        return codigo;
    }

    public String getTitulo() {
        return titulo;
    }

    public int getAnoPublicacion() {
        return anoPublicacion;
    }

    public boolean isDisponibilidad() {
        return disponibilidad;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        RecursoBase that = (RecursoBase) o;
        return codigo == that.codigo && anoPublicacion == that.anoPublicacion && disponibilidad == that.disponibilidad && Objects.equals(titulo, that.titulo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(codigo, titulo, anoPublicacion, disponibilidad);
    }

    @Override
    public String toString() {
        return "RecursoBase{" +
                "codigo=" + codigo +
                ", titulo='" + titulo + '\'' +
                ", añoPublicacion=" + anoPublicacion +
                ", disponibilidad=" + disponibilidad +
                '}';
    }
}
