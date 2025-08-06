package com.abstracao_bootcamp.model;

public class Curso extends Conteudo{

	private int cargaHoraria;
	
	@Override
	public double calcularXp() {
		return TABELA_XP.CURSO_XP.valor *cargaHoraria;
	}
	
	public Curso(){
		
	}

	@Override
	public String toString() {
		return "Curso ["+"titulo=" + getTitulo() + ", descrição=" + getDescricao() + ", carga horaria="
				+ cargaHoraria + "]";
	}

	public int getCargaHoraria() {
		return this.cargaHoraria;
	}
	
	public void setCargaHoraria(int carga) {
		this.cargaHoraria = carga;
	}
}
