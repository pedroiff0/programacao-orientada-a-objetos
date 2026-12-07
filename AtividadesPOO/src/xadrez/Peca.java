package xadrez;

public abstract class Peca {
    private String cor;
    private Posicao posicao;

    public Peca(String cor, Posicao posicao) {
        this.cor = cor;
        this.posicao = posicao;
    }

    public String getCor() {
        return cor;
    }

    public Posicao getPosicao() {
        return posicao;
    }

    public void setPosicao(Posicao posicao) {
        this.posicao = posicao;
    }

    public boolean mover(Posicao destino) {
        if (!movimentoValido(destino)) {
            return false;
        }
        posicao = destino;
        return true;
    }

    protected int abs(int numero) {
        if (numero < 0) {
            return -numero;
        }
        return numero;
    }

    protected boolean destinoValido(Posicao destino) {
        boolean dentroDoTabuleiro = destino.getLinha() >= 0 && destino.getLinha() <= 7
                && destino.getColuna() >= 0 && destino.getColuna() <= 7;
        boolean mudouDeCasa = destino.getLinha() != posicao.getLinha()
                || destino.getColuna() != posicao.getColuna();
        return dentroDoTabuleiro && mudouDeCasa;
    }

    public abstract boolean movimentoValido(Posicao destino);

    public abstract String getSimbolo();
}