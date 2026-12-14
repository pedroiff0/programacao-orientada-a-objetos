package lista.teste;

public class SMS implements Alertavel {
    @Override
    public void enviar(String mensagem) {
        System.out.println("SMS: " + mensagem);
    }
}
