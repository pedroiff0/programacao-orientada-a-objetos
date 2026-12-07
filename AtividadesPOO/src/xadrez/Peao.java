package xadrez;

public class Peao extends Peca {
    public Peao(String cor, Posicao posicao) {
        super(cor, posicao);
    }

    @Override
    public boolean movimentoValido(Posicao destino) {
        if (!destinoValido(destino)) {
            return false;
        }
        int difLinha = destino.getLinha() - getPosicao().getLinha();
        int difColuna = destino.getColuna() - getPosicao().getColuna();
        if (difColuna != 0) {
            return false;
        }
        if (getCor().equals("branca")) {
            return difLinha == 1;
        }
        return difLinha == -1;
    }

    @Override
    public String getSimbolo() {
        if (getCor().equals("branca")) {
            return "♙";
        }
        return "♟";
    }
}