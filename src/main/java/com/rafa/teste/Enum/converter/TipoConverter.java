/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.rafa.teste.Enum.converter;
import java.util.stream.Stream;

import com.rafa.teste.Enum.TIPO;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;
@Converter(autoApply = true)

/**
 *
 * @author rafael
 */
public class TipoConverter implements AttributeConverter<TIPO, String>{
    
    @Override
	public String convertToDatabaseColumn(TIPO tipo) {
		if(tipo == null) {
			return null;
		}
		return tipo.getValue();
	}

	@Override
	public TIPO convertToEntityAttribute(String value) {
		if(value == null) {
			return null;
		}
		return Stream.of(TIPO.values()).filter(c -> c.getValue().equals(value))
				.findFirst().orElseThrow(IllegalArgumentException::new);
	}
    
}
