package animais;

public class Peixe extends Aquatico implements Nadador {

	public Peixe(String nome) {
		super(nome);
	}

	@Override
	public void nadar() {
		System.out.println("Peixe " + obterNome() + " está nadando!");
	}

}
