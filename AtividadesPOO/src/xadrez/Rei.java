package xadrez;

public class Rei extends Peca {
    public Rei(String cor, Posicao posicao) {
        super(cor, posicao);
    }

    @Override
    public boolean movimentoValido(Posicao destino) {
        if (!destinoValido(destino)) {
            return false;
        }
        int difLinha = destino.getLinha() - getPosicao().getLinha();
        int difColuna = destino.getColuna() - getPosicao().getColuna();
        return abs(difLinha) <= 1 && abs(difColuna) <= 1;
    }

    @Override
    public String getSimbolo() {
        if (getCor().equals("branca")) {
            return "♔";
        }
        return "♚";
    }
}