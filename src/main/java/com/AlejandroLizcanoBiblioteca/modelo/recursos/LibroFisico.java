package com.AlejandroLizcanoBiblioteca.modelo.recursos;

public class LibroFisico extends  RecursoBase{
    private String autor;
    private String ISBN;

    public LibroFisico(int codigo, String titulo, int añoPublicacion, boolean disponibilidad, String autor, String ISBN) {
        super(codigo, titulo, añoPublicacion, disponibilidad);
        this.autor = autor;
        this.ISBN = ISBN;
        boolean prestable = true;
        if (anoPublicacion < 1923) {
            prestable = false;
        }
    }


    @Override
    public String toString() {
        return "LibroFisico{" +
                "autor='" + autor + '\'' +
                ", ISBN='" + ISBN + '\'' +
                '}';
    }


}
