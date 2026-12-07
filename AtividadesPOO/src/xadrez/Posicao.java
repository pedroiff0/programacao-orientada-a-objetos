package xadrez;

public class Posicao {
    private int linha;
    private int coluna;

    public Posicao(int linha, int coluna) {
        this.linha = linha;
        this.coluna = coluna;
    }

    public int getLinha() {
        return linha;
    }

    public int getColuna() {
        return coluna;
    }

    // Converte "e2" em linha 1 e coluna 4; retorna null se o texto não for uma casa válida.
    public static Posicao deNotacao(String texto) {
        if (texto.length() != 2) {
            return null;
        }
        char letra = texto.charAt(0);
        char numero = texto.charAt(1);
        if (letra < 'a' || letra > 'h' || numero < '1' || numero > '8') {
            return null;
        }
        return new Posicao(numero - '1', letra - 'a');
    }

    @Override
    public String toString() {
        return "" + (char) ('a' + coluna) + (linha + 1);
    }
}