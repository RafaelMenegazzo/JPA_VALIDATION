/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.rafa.teste.model;

import com.rafa.teste.Enum.TIPO;
import com.rafa.teste.Enum.converter.TipoConverter;
import jakarta.persistence.*;

/**
 *
 * @author rafael
 */

@Entity
@Table(name = "UserEmpresa")
public class UserEmpresa {
	
	
    public UserEmpresa() {}

    @EmbeddedId
    private UserEmpresaId id;
    
    
     @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("usuario")  // nome do campo dentro de UserEmpresaId
    @JoinColumn(name = "usuario_id")
    private Usuario usuario;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("empresa")  // nome do campo dentro de UserEmpresaId
    @JoinColumn(name = "empresa_id")
    private Empresa empresa;

 
    @Enumerated(EnumType.STRING)
    @Column(name = "Tipo", nullable = false)
    @Convert(converter = TipoConverter.class)
    private TIPO tipo;

    public UserEmpresaId getId() {
        return id;
    }

    public void setId(UserEmpresaId id) {
        this.id = id;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public Empresa getEmpresa() {
        return empresa;
    }

    public void setEmpresa(Empresa empresa) {
        this.empresa = empresa;
    }
    
    

    public TIPO getTipo() {
        return tipo;
    }

    public void setTipo(TIPO tipo) {
        this.tipo = tipo;
    }
}
	
