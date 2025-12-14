/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.rafa.teste.dao;

import com.rafa.teste.model.UserEmpresa;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.NoResultException;
import jakarta.persistence.Persistence;

/**
 *
 * @author rafael
 */
public final class UserEmpresaDao {
    
    public static UserEmpresaDao uem;
    public EntityManagerFactory emf = Persistence.createEntityManagerFactory("caribe");
    
    public UserEmpresa buscarVinculo(int userId, int empresaId) {
        
   
    EntityManager em = emf.createEntityManager();

    try {
        return em.createQuery(
            "SELECT ue FROM UserEmpresa ue " +
            "WHERE ue.usuario.idUsuario = :u " +
            "AND ue.empresa.idEmpresa = :e",
            UserEmpresa.class
        )
        .setParameter("u", userId)
        .setParameter("e", empresaId)
        .getSingleResult();

    } catch (NoResultException e) {
        
        return null;
    } finally {
        em.close();
    }
}
    
    public boolean usuarioPertenceEmpresa(int userId, int empresaId) {

    EntityManager em = emf.createEntityManager();

    Long count = em.createQuery(
        "SELECT COUNT(ue) FROM UserEmpresa ue " +
        "WHERE ue.usuario.idUsuario = :u " +
        "AND ue.empresa.idEmpresa = :e",
        Long.class
    )
    .setParameter("u", userId)
    .setParameter("e", empresaId)
    .getSingleResult();

    em.close();
    return count > 0;
}
    
    
    
    public static UserEmpresaDao getInstance(){
        if(uem == null) uem = new UserEmpresaDao();
        
        return uem;
    }
}
