package interfaces;

public class SistemaNotificacao {
	public void enviarAlerta(Alertavel destino) {
		destino.enviar("Sistema fora do ar!");
	}
}
