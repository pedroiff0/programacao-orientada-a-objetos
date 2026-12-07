package aula09;

import java.util.Objects;

public class Pessoa {
	private String nome;
	private String cpf;
	
	public Pessoa(String nome, String cpf) {
		this.nome = nome;
		this.cpf = cpf;
	}
	
	public String getNome() {
		return nome;
	}
	
	public String getCpf() {
		return cpf;
	}
	
	// tem que ser Object se nao nao é sobrescrita
	@Override
	public boolean equals(Object obj) {
		
		if (this == obj)
			return true;
		
		if (getClass() != obj.getClass()) 
			return false;
		
		if (obj == null)
			return false;
		
		Pessoa destino = (Pessoa) obj;
		
		return (cpf.equals(destino.getCpf()));
		
		// return super.equals(obj);
	}
	
	@Override
	public int hashCode() {
		// Objects no plural: classes utilitárias, chamando direto da classe nao do objeto;
		// Métodos Estáticos;
		return Objects.hashCode(cpf);
	}
	
}
