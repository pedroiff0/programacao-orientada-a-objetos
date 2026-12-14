package lista.teste;

public class Email implements Alertavel {
    @Override
    public void enviar(String mensagem) {
        System.out.println("E-mail: " + mensagem);
    }
}
