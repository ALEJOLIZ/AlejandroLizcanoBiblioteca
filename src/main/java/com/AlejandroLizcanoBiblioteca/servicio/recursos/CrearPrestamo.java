package com.AlejandroLizcanoBiblioteca.servicio.recursos;

import com.AlejandroLizcanoBiblioteca.modelo.Excepciones.ObjetoNoPrestableException;
import com.AlejandroLizcanoBiblioteca.modelo.recursos.RecursoBase;
import com.AlejandroLizcanoBiblioteca.modelo.usuarios.Usuario;

public class CrearPrestamo implements FabricaPrestamo {

    @Override
    public RecursoBase crearPrestamo(TipoPrestamo tipoPrestamo, Usuario correo, Object... args) throws ObjetoNoPrestableException {
        switch (tipoPrestamo) {

        }
    }
}
