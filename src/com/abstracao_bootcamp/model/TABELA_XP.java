package com.abstracao_bootcamp.model;

public enum TABELA_XP {
	
	CURSO_XP(10),
	MENTORIA_XP(5);
	
	public double valor;
	
	TABELA_XP(double valor){
		this.valor=valor;
	}
}
