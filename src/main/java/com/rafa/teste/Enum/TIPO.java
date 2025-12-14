/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.rafa.teste.Enum;

/**
 *
 * @author rafael
 */
public enum TIPO {
    
        ADMINISTRADOR("adm"),
	COLABORADOR("colaborador");
	
	
	private String value;
	
	private TIPO(String value) {
		this.value = value;
	}

	public String getValue() {
		return value;
	}
	
	@Override
	public String toString() {
		return value;
	}
	
    
}
