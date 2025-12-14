/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.rafa.teste.dao;

import com.rafa.teste.model.UserEmpresa;
import com.rafa.teste.model.Usuario;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.NoResultException;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;

/**
 *
 * @author rafael
 */
public final class UsuarioDao {
    
    public static UsuarioDao us;
    
    public Usuario existe(String login, String senha){
      
        try{
            
            EntityManagerFactory emf = Persistence.createEntityManagerFactory("caribe");
            EntityManager em = emf.createEntityManager();
            Query q = em.createQuery("SELECT u FROM Usuario u where u.login = :l AND u.senha = :s", Usuario.class);
        
            q.setParameter("l", login);
            q.setParameter("s", senha);
            Usuario u = (Usuario) q.getSingleResult();
             
            return u;
        }catch(NoResultException ex){
            return null;
        }
  
    }
       
    
    
    
    public static UsuarioDao getInstance(){
        if(us == null) us = new UsuarioDao();
        
        return us;
    }
    
    
}
