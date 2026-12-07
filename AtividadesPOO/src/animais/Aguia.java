package animais;

public class Aguia extends Ave implements Voador{

	public Aguia (String nome) {
		super(nome);
	}
	
	public void voar() {
		System.out.println("Águia " + obterNome() + " está voando!");
	}
	
}
