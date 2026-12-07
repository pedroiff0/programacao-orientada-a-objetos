package quiz;

public class Alternativa{
	private String descricao;
	private boolean correta;
	
	public Alternativa(String descricao, boolean correta) {
		this.descricao = descricao;
		this.correta = correta;
	}
	
	public String obterDescricao() {
		return descricao;
	}
	
	public boolean estaCorreta() {
		return correta;
	}
	
}
