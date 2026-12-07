package xadrez;

public class Cavalo extends Peca {
    public Cavalo(String cor, Posicao posicao) {
        super(cor, posicao);
    }

    @Override
    public boolean movimentoValido(Posicao destino) {
        if (!destinoValido(destino)) {
            return false;
        }
        int difLinha = destino.getLinha() - getPosicao().getLinha();
        int difColuna = destino.getColuna() - getPosicao().getColuna();
        return (abs(difLinha) == 2 && abs(difColuna) == 1) || (abs(difLinha) == 1 && abs(difColuna) == 2);
    }

    @Override
    public String getSimbolo() {
        if (getCor().equals("branca")) {
            return "♘";
        }
        return "♞";
    }
}