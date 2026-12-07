package xadrez;

public class Rainha extends Peca {
    public Rainha(String cor, Posicao posicao) {
        super(cor, posicao);
    }

    @Override
    public boolean movimentoValido(Posicao destino) {
        if (!destinoValido(destino)) {
            return false;
        }
        int difLinha = destino.getLinha() - getPosicao().getLinha();
        int difColuna = destino.getColuna() - getPosicao().getColuna();
        return difLinha == 0 || difColuna == 0 || abs(difLinha) == abs(difColuna);
    }

    @Override
    public String getSimbolo() {
        if (getCor().equals("branca")) {
            return "♕";
        }
        return "♛";
    }
}