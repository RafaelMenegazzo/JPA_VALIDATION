/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.rafa.teste.dao;


import com.rafa.teste.model.Pessoa;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.TypedQuery;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author rafael
 */
public final class PessoaDao {
    
    public static PessoaDao ps;
    EntityManagerFactory emf = Persistence.createEntityManagerFactory("caribe");
    
    
    public void inserir(Pessoa p){
        
        try{
       
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        em.persist(p);
        em.getTransaction().commit();
        
        em.close();
        
        }catch(Exception e){
            e.printStackTrace();
        }
            
    }
    
    public List<Pessoa> listarTodos(Integer id) {

    
    EntityManager em = emf.createEntityManager();

    try {
        TypedQuery<Pessoa> query =
            em.createQuery("SELECT p FROM Pessoa p WHERE p.empresa.idEmpresa = :id", Pessoa.class);
            query.setParameter("id", id);
        
        return query.getResultList();

    } catch (Exception e) {
        e.printStackTrace();
        return new ArrayList<>();
    } finally {
        em.close();
    }
}
        
    
    public static PessoaDao getInstance(){
        if(ps == null){
            ps = new PessoaDao();
        }
     return ps;
    }
    
}
