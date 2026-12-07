package animais;

public class Morcego extends Mamifero implements Voador{

	public Morcego (String nome) {
		super(nome);
	}

	@Override
	public void voar() {
		System.out.println("Morcego " + obterNome() + " está voando.");
	}
	
}
