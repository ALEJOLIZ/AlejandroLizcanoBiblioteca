package com.AlejandroLizcanoBiblioteca.servicio.recursos;

import com.AlejandroLizcanoBiblioteca.modelo.Excepciones.ObjetoNoPrestableException;
import com.AlejandroLizcanoBiblioteca.modelo.recursos.RecursoBase;
import com.AlejandroLizcanoBiblioteca.modelo.usuarios.Usuario;

public interface FabricaPrestamo {
    RecursoBase crearPrestamo(TipoPrestamo tipoPrestamo, Usuario correo, Object... args) throws ObjetoNoPrestableException;
}
