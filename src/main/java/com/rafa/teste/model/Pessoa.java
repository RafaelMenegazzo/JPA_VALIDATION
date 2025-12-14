
package com.rafa.teste.model;

import jakarta.persistence.*;
import java.io.Serializable;

/**
 *
 * @author rafael
 */


@Entity
@Table(name="PESSOA")
public class Pessoa implements Serializable{
    public Pessoa(){
    }
    	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
        @Column(name="IDPESSOA")
	private int idPessoa;
	@Column(name="NOME")
	private String nome;
        
        @ManyToOne
        @JoinColumn(name = "id_empresa")
        private Empresa empresa;

    public Empresa getEmpresa() {
        return empresa;
    }

    public void setEmpresa(Empresa empresa) {
        this.empresa = empresa;
    }
        
        
	
	public int getIdPessoa() {
		return idPessoa;
	}
	public void setIdPessoa(int idPessoa) {
		this.idPessoa = idPessoa;
	}
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}

   
        
        
    
}
