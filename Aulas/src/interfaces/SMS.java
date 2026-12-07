package interfaces;

public class SMS extends Notificacao {

	@Override 
	public void enviar(String mensagem) { 
		System.out.println("Painel Luminoso: " + mensagem); 
	}
}
