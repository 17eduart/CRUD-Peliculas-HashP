package com.epn.conexion.demonconexion;

import com.epn.conexion.modelo.Crud;
import com.epn.conexion.modelo.Pelicula;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;

import java.util.List;

public class lmlCrud implements Crud {
    private EntityManager em;
    public lmlCrud(EntityManager em) {this.em=em;}

    public List<Pelicula> listarTodo(){
        TypedQuery<Pelicula> query = em.createQuery("SELECT p FROM Pelicula p", Pelicula.class);
        return query.getResultList();
    }

    public Pelicula buscar(Integer id){
        return em.find(Pelicula.class, id);
    }

    public void insertar(Pelicula pelicula){
        em.getTransaction().begin();
        em.persist(pelicula);
        em.getTransaction().commit();
    }

    public void actualizar(Pelicula pelicula){
        em.getTransaction().begin();
        em.merge(pelicula);
        em.getTransaction().commit();
    }

    public void eliminar(Integer id){
        em.getTransaction().begin();
        Pelicula pelicula = em.find(Pelicula.class, id);
        if (pelicula != null){
            em.remove(pelicula);
        }
        em.getTransaction().commit();
    }

}
