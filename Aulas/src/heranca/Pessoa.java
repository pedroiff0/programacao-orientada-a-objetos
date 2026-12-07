package heranca;

import java.time.LocalDate;

public class Pessoa extends Object {
	private String nome;
 	String cpf;
 	LocalDate nascimento;
 	
 	public void apresentar() { 
 		System.out.println("Olá, meu nome é " + nome); 
 	}
 	
 	public void definirNome(String nome) {
 		this.nome = nome;
 	}	
}