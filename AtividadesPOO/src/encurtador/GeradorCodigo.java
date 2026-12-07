package encurtador;

import java.util.Random;

public class GeradorCodigo {
    private static final String CARACTERES = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
    private Random random;

    public GeradorCodigo() {
        this.random = new Random();
    }

    public String gerarCodigo() {
        StringBuilder codigo = new StringBuilder();
        for (int i = 0; i < 4; i++) {
            int posicao = random.nextInt(CARACTERES.length());
            codigo.append(CARACTERES.charAt(posicao));
        }
        return codigo.toString();
    }
}