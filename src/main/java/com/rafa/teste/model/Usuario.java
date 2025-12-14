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
@Table(name="USUARIO")
public class Usuario {
    
    @Id
	@GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "IDUSUARIO")
	private int idUsuario;
	@Column(name = "LOGIN")
	private String login;
        @Column(name = "SENHA")
	private String senha;
	
	@OneToMany(mappedBy = "usuario")
	private List<UserEmpresa> empresas;
	
	public int getIdUsuario() {
		return idUsuario;
	}
	public void setIdUsuario(int idUsuario) {
		this.idUsuario = idUsuario;
	}
	
	public List<UserEmpresa> getEmpresas() {
		return empresas;
	}
	public void setEmpresas(List<UserEmpresa> empresas) {
		this.empresas = empresas;
	}
	
	public int getId_usuario() {
		return idUsuario;
	}
	public void setId_usuario(int id_usuario) {
		this.idUsuario = id_usuario;
	}
	public String getLogin() {
		return login;
	}
	public void setLogin(String login) {
		this.login = login;
	}
	public String getSenha() {
		return senha;
	}
	public void setSenha(String senha) {
		this.senha = senha;
	}
    
}
