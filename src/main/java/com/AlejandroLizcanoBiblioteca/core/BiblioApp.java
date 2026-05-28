package com.AlejandroLizcanoBiblioteca.core;

import com.AlejandroLizcanoBiblioteca.modelo.recursos.LibroFisico;
import com.AlejandroLizcanoBiblioteca.modelo.recursos.RecursoBase;
import com.AlejandroLizcanoBiblioteca.modelo.recursos.RecursoDigital;
import com.AlejandroLizcanoBiblioteca.modelo.recursos.Revista;

public class BiblioApp {
    static void main(String[] args) {
        RecursoBase r1 = new LibroFisico(123,"POO en Java", 2005, true, "Pepito Perez", "1111111111111111");
        RecursoBase r2 = new LibroFisico(124,"Python Basico", 2010, true, "Juan Fernandez", "12345678911111");
        RecursoBase r3 = new Revista(125,"Robotica Industrial", 1922, true, 5, "Panamericana");
        RecursoBase r4 = new Revista(126,"Programacion Basica", 1950, true, 2, "Panamericana");
        RecursoBase r5 = new RecursoDigital(127,"Aprender a Programar", 2000, true, "programar.com");
        RecursoBase r6 = new RecursoDigital(128,"Aprende ROS", 2019, true, "ros.com");

    }
}
