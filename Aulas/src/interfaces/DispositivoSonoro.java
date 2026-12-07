package interfaces;

public class DispositivoSonoro implements Alertavel {
	@Override
	public void enviar (String mensagem) {
		System.out.println("Painel Luminoso: " + mensagem);
	}
}
