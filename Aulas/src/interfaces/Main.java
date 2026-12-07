package interfaces;

public class Main {

	public static void main(String[] args) {
		SistemaNotificacao sistema = new SistemaNotificacao();
		
		Alertavel alerta1 = new SMS();
		Alertavel alerta2 = new Email();
		Alertavel alerta3 = new PainelLuminoso();
		
		sistema.enviarAlerta(alerta1);
		sistema.enviarAlerta(alerta2);
		sistema.enviarAlerta(alerta3);
	}
	
}
