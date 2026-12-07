package animais;

public abstract class Animal {

	private String nome;

	public Animal(String nome) {
		this.nome = nome;
	}

	public String obterNome() {
		return nome;
	}

}
