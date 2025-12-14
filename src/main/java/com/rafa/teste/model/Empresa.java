/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.rafa.teste.model;

import jakarta.persistence.*;
import java.util.List;


/**
 *
 * @author rafael
 */

@Entity
@Table(name = "EMPRESA")
public class Empresa {
    
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
     @Column(name = "IDEMPRESA")
    private int idEmpresa;
    
    @Column(name = "NOMEEMPRESA")
    private String nomeEmpresa;
    
    @OneToMany(mappedBy = "empresa")
    private List<UserEmpresa> usuarios;
    
    @OneToMany(mappedBy = "empresa")
    private List<Pessoa> pessoas;
    
    
     public List<Pessoa> getPessoas() { return pessoas; }
     public void setPessoas(List<Pessoa> pessoas) { this.pessoas = pessoas; }
  
    public List<UserEmpresa> getUsuarios() {
        return usuarios;
        
    }
 
    public void setUsuarios(List<UserEmpresa> usuarios) {
        this.usuarios = usuarios;
    }
    
    public int getIdEmpresa() {
        return idEmpresa;
    }

    public void setIdEmpresa(int idEmpresa) {
        this.idEmpresa = idEmpresa;
    }

    public String getNomeEmpresa() {
        return nomeEmpresa;
    }

    public void setNomeEmpresa(String nomeEmpresa) {
        this.nomeEmpresa = nomeEmpresa;
    }
    
    
    
}
