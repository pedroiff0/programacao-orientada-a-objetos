package xadrez;

public class Bispo extends Peca {
    public Bispo(String cor, Posicao posicao) {
        super(cor, posicao);
    }

    @Override
    public boolean movimentoValido(Posicao destino) {
        if (!destinoValido(destino)) {
            return false;
        }
        int difLinha = destino.getLinha() - getPosicao().getLinha();
        int difColuna = destino.getColuna() - getPosicao().getColuna();
        return abs(difLinha) == abs(difColuna);
    }

    @Override
    public String getSimbolo() {
        if (getCor().equals("branca")) {
            return "♗";
        }
        return "♝";
    }
}