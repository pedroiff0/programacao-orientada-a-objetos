package interfaces;

public abstract class Notificacao implements Alertavel {

	public void enviar(String mensagem) {
		System.out.println("E-mail:" + mensagem);
	}
}
