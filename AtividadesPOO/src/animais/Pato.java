package animais;

public class Pato extends Ave implements Voador, Nadador {

	public Pato(String nome) {
		super(nome);
	}
	
	public void voar() {
		System.out.println("Pato " + obterNome() + " está voando!");
	}
	
	public void nadar() {
		System.out.println("Pato " + obterNome() + " está nadando!");
	}
	
}
