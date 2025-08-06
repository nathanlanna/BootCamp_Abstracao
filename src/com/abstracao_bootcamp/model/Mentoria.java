package com.abstracao_bootcamp.model;

import java.time.LocalDate;

public class Mentoria extends Conteudo {
	
	private LocalDate data;
	
	@Override
	public double calcularXp() {
		
		return TABELA_XP.MENTORIA_XP.valor + 20d;
	}

	public Mentoria() {
		
	}

	@Override
	public String toString() {
		return "Mentoria ["+"titulo=" + getTitulo() + ", descrição=" + getDescricao() + ", data=" + data + "]";
	}

	public LocalDate getData() {
		return data;
	}

	public void setData(LocalDate data) {
		this.data = data;
	}
	
	
}
