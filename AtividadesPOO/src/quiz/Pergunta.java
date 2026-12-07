package quiz;

import java.util.*;

public abstract class Pergunta {

	private String enunciado;
	private double valor;
	private List<Alternativa> alternativas;
	
	public Pergunta(String enunciado, double valor) {
		this.enunciado = enunciado;
		this.valor = valor;
		alternativas = new ArrayList<>();
	}
	
	public abstract void adicionarAlternativa(String enunciado, boolean correta);
	
	public String obterEnunciado() {
		return enunciado;
	}
	
	public double obterValor() {
		return valor;
	}
	
	public abstract void verificarResposta(List<Integer> opcoes);
	
	public List<Alternativa> obterAlternativas() {
		return alternativas;
	}
	
	private int quantidadeCorretas() {
		int quantidade = 0;
		
		for (Alternativa alternativa: alternativas) {
			if (alternativa.estaCorreta()) {
				quantidade++;
			}
		}
		return quantidade;
	}
	
}
