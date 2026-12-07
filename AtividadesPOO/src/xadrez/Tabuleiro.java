package xadrez;

public class Tabuleiro {
    private Peca[][] casas = new Peca[8][8];

    public Tabuleiro() {
        for (int coluna = 0; coluna < 8; coluna++) {
            casas[1][coluna] = new Peao("branca", new Posicao(1, coluna));
            casas[6][coluna] = new Peao("preta", new Posicao(6, coluna));
        }
        posicionarFundo(0, "branca");
        posicionarFundo(7, "preta");
    }

    private void posicionarFundo(int linha, String cor) {
        casas[linha][0] = new Torre(cor, new Posicao(linha, 0));
        casas[linha][1] = new Cavalo(cor, new Posicao(linha, 1));
        casas[linha][2] = new Bispo(cor, new Posicao(linha, 2));
        casas[linha][3] = new Rainha(cor, new Posicao(linha, 3));
        casas[linha][4] = new Rei(cor, new Posicao(linha, 4));
        casas[linha][5] = new Bispo(cor, new Posicao(linha, 5));
        casas[linha][6] = new Cavalo(cor, new Posicao(linha, 6));
        casas[linha][7] = new Torre(cor, new Posicao(linha, 7));
    }

    public Peca getPeca(Posicao posicao) {
        return casas[posicao.getLinha()][posicao.getColuna()];
    }

    public boolean mover(Posicao origem, Posicao destino) {
        Peca peca = getPeca(origem);
        if (peca == null || !peca.mover(destino)) {
            return false;
        }
        casas[destino.getLinha()][destino.getColuna()] = peca;
        casas[origem.getLinha()][origem.getColuna()] = null;
        return true;
    }

    public void imprimir() {
        imprimir(casas);
    }

    public void imprimirAposMovimento(Posicao origem, Posicao destino) {
        Peca[][] copia = new Peca[8][8];
        for (int linha = 0; linha < 8; linha++) {
            for (int coluna = 0; coluna < 8; coluna++) {
                copia[linha][coluna] = casas[linha][coluna];
            }
        }
        copia[destino.getLinha()][destino.getColuna()] = copia[origem.getLinha()][origem.getColuna()];
        copia[origem.getLinha()][origem.getColuna()] = null;
        imprimir(copia);
    }

    private void imprimir(Peca[][] matriz) {
        System.out.println("   a  b  c  d  e  f  g  h");
        for (int linha = 7; linha >= 0; linha--) {
            System.out.print((linha + 1) + "  ");
            for (int coluna = 0; coluna < 8; coluna++) {
                if (matriz[linha][coluna] == null) {
                    System.out.print(".  ");
                } else {
                    System.out.print(matriz[linha][coluna].getSimbolo() + "  ");
                }
            }
            System.out.println();
        }
        System.out.println("   a  b  c  d  e  f  g  h");
    }
}