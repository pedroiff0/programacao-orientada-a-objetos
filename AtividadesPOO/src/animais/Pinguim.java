package animais;

public class Pinguim extends Ave implements Nadador {

	public Pinguim(String nome) {
		super(nome);
	}

	@Override
	public void nadar() {
		System.out.println("Pinguim " + obterNome() + " está nadando!");
	}
}
