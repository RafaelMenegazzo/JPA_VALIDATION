/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.rafa.teste.dao;

import com.rafa.teste.model.Empresa;
import com.rafa.teste.model.UserEmpresa;
import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author rafael
 */
public final class EmpresaDAO {
    
    public static EmpresaDAO EmpresaDao;
    public static final EntityManagerFactory emf = Persistence.createEntityManagerFactory("caribe");
    
    public boolean Verificar(Integer id_user, Integer id_emp){
      
        try{
            
            EntityManager em = emf.createEntityManager();
            Query q = em.createQuery("SELECT ue FROM UserEmpresa ue where ue.id.empresaId = :e AND ue.id.usuarioId = :u", UserEmpresa.class);
        
            q.setParameter("u", id_user);
            q.setParameter("e", id_emp);
        
            UserEmpresa ue = (UserEmpresa) q.getSingleResult();
            
            return true;
        }catch(NoResultException ex){
            return false;
        }
  
    }
    
    public Empresa retEmpresa(Integer id){
            
            try{
                EntityManagerFactory emf = Persistence.createEntityManagerFactory("caribe");
                EntityManager em = emf.createEntityManager();
                Query query = em.createQuery("SELECT u FROM Empresa u WHERE u.idEmpresa = :id", Empresa.class);
                
                query.setParameter("id", id);
                        
                Empresa emp = (Empresa) query.getSingleResult();
                
                return emp;
            
            } catch(NoResultException ex){
                return null;
        }
    }
    
public List<Empresa> listarTodos() {

    
    EntityManager em = emf.createEntityManager();

    try {
        TypedQuery<Empresa> query =
            em.createQuery("SELECT e FROM Empresa e", Empresa.class);

        return query.getResultList();

    } catch (Exception e) {
        e.printStackTrace();
        return new ArrayList<>();
    } finally {
        em.close();
    }
}
   
    public static EmpresaDAO getInstance(){
        if(EmpresaDao == null){
            EmpresaDao = new EmpresaDAO();
        }
        return EmpresaDao;
    }
    
}
