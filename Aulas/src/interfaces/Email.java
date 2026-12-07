package interfaces;

public class Email extends Notificacao {
	
	@Override
	public void enviar(String mensagem) {
		System.out.println("E-mail:" + mensagem);
	}
}
