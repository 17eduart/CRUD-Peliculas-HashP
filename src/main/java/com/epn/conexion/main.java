package com.epn.conexion;

import com.epn.conexion.modelo.Crud;
import com.epn.conexion.modelo.Pelicula;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Persistence;
import com.epn.conexion.demonconexion.lmlCrud;

public class main {
    public static void main(String[] args) {
        EntityManager em = Persistence.createEntityManagerFactory("CineUp").createEntityManager();
        Crud crud = new lmlCrud(em);
        for (Pelicula p: crud.listarTodo()){
            System.out.println(p);
        }

        System.out.println("Buscar por ID: "+crud.buscar(14));
        crud.actualizar(new Pelicula(14, "Gladiador-Modificado","Eduart",2001,"Sexo"));
    }
}
