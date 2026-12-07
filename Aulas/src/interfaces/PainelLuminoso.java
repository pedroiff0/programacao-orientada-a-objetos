package interfaces;

public class PainelLuminoso implements Alertavel {
	@Override
	public void enviar (String mensagem) {
		System.out.println("Painel Luminoso: " + mensagem);
	}
}
