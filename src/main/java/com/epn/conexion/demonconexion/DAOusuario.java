package com.epn.conexion.demonconexion;

import com.epn.conexion.modelo.Usuario;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.TypedQuery;

public class DAOusuario {
    private EntityManager em;
    public DAOusuario(EntityManager em){this.em=em;}
    public Usuario buscarPorUsuario(String username){
        try {
            TypedQuery<Usuario> query = em.createQuery(
                    "SELECT u FROM Usuario u WHERE u.username=:username", Usuario.class
            );
            query.setParameter("username", username);
            return query.getSingleResult();
        } catch (NoResultException e) {
            return null;
        }
    }

    public void registrar(Usuario usuario){
        em.getTransaction().begin();
        em.persist(usuario);
        em.getTransaction().commit();

    }
}
