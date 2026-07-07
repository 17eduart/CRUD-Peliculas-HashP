package com.epn.conexion.modelo;

import java.util.List;

public interface Crud {
    public List<Pelicula> listarTodo();

    public Pelicula buscar(Integer Id);

    void insertar(Pelicula pelicula);
    void actualizar(Pelicula pelicula);
    void eliminar(Integer id);
}
