package com.abstracao_bootcamp.model;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Set;

public class Bootcamp {

	private String nome;
	
	private String descricao;
	
	private final LocalDate dataDeInicio = LocalDate.now();
	
	private final LocalDate dataFim = dataDeInicio.plusDays(45);
	
	private Set<Conteudo> conteudos = new LinkedHashSet<Conteudo>();
	
	private Set<Dev> inscritos = new HashSet<Dev>();

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	public Set<Conteudo> getConteudos() {
		return conteudos;
	}

	public void setConteudos(Set<Conteudo> conteudos) {
		this.conteudos = conteudos;
	}

	public Set<Dev> getInscritos() {
		return inscritos;
	}

	public void setInscritos(Set<Dev> inscritos) {
		this.inscritos = inscritos;
	}

	@Override
	public int hashCode() {
		return Objects.hash(conteudos, dataDeInicio, dataFim, descricao, inscritos, nome);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj) {
			return true;}
		if (obj == null || obj.getClass()!= this.getClass()) {
			return false;}
		Bootcamp other = (Bootcamp) obj;
		return Objects.equals(conteudos, other.conteudos) && Objects.equals(dataDeInicio, other.dataDeInicio)
				&& Objects.equals(dataFim, other.dataFim) && Objects.equals(descricao, other.descricao)
				&& Objects.equals(inscritos, other.inscritos) && Objects.equals(nome, other.nome);
	}
	
	
}
