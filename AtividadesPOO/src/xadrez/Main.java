package xadrez;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// esse deu trabalho pra fazer hein

public class Main {
    static Scanner sc = new Scanner(System.in);
    static List<Peca> pecas = new ArrayList<>();
    static Tabuleiro tabuleiro = new Tabuleiro();

    public static void main(String[] args) {
        boolean sair = false;
        while (!sair) {
            System.out.println();
            System.out.println("=== Menu principal ===");
            System.out.println("1 - Peças avulsas (criar, consultar e mover)");
            System.out.println("2 - Tabuleiro (opcional)");
            System.out.println("0 - Sair");

            switch (lerTexto("Opção: ")) {
                case "1":
                    menuPecas();
                    break;
                case "2":
                    menuTabuleiro();
                    break;
                case "0":
                    // Entrada: 0
                    // Saída esperada: Programa encerrado.
                    System.out.println("Programa encerrado.");
                    sair = true;
                    break;
                default:
                    // Entrada: 9 (ou qualquer texto fora do menu)
                    // Saída esperada: Opção inválida.
                    System.out.println("Opção inválida.");
            }
        }
    }

    // ---------- Peças avulsas ----------

    static void menuPecas() {
        boolean voltar = false;
        while (!voltar) {
            System.out.println();
            System.out.println("=== Peças avulsas ===");
            System.out.println("1 - Criar peça");
            System.out.println("2 - Listar peças e posições atuais");
            System.out.println("3 - Verificar movimento de uma peça");
            System.out.println("4 - Mover uma peça");
            System.out.println("5 - Testar um destino com todas as peças (polimorfismo)");
            System.out.println("0 - Voltar");

            switch (lerTexto("Opção: ")) {
                case "1":
                    criarPecaMenu();
                    break;
                case "2":
                    listarPecas();
                    break;
                case "3":
                    verificarMovimento();
                    break;
                case "4":
                    moverPeca();
                    break;
                case "5":
                    testarDestino();
                    break;
                case "0":
                    voltar = true;
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        }
    }

    static void criarPecaMenu() {
        // Entrada: tipo "torre", cor "branca", posição "a1"
        // Saída esperada: Peça criada: Torre (branca) em a1.
        // Entrada: tipo "dama" (ou cor "azul")
        // Saída esperada: Tipo ou cor inválidos.
        // Entrada: posição "z9", "a" ou "11"
        // Saída esperada: Posição inválida: use letra de a a h e número de 1 a 8 (ex: e2).
        String tipo = lerTexto("Tipo (rei, rainha, torre, bispo, cavalo, peao): ");
        String cor = lerTexto("Cor (branca ou preta): ");
        Posicao posicao = lerPosicao("Posição inicial (ex: e2): ");
        if (posicao == null) {
            return;
        }
        Peca nova = criarPeca(tipo, cor, posicao);
        if (nova == null) {
            System.out.println("Tipo ou cor inválidos.");
            return;
        }
        pecas.add(nova);
        System.out.println("Peça criada: " + descrever(nova) + ".");
    }

    static Peca criarPeca(String tipo, String cor, Posicao posicao) {
        if (!cor.equals("branca") && !cor.equals("preta")) {
            return null;
        }
        switch (tipo) {
            case "rei":
                return new Rei(cor, posicao);
            case "rainha":
                return new Rainha(cor, posicao);
            case "torre":
                return new Torre(cor, posicao);
            case "bispo":
                return new Bispo(cor, posicao);
            case "cavalo":
                return new Cavalo(cor, posicao);
            case "peao":
            case "peão":
                return new Peao(cor, posicao);
            default:
                return null;
        }
    }

    static void listarPecas() {
        // Com as peças Torre (branca) em a1 e Cavalo (preta) em b8 criadas:
        // Saída esperada:
        // 1 - Torre (branca) em a1
        // 2 - Cavalo (preta) em b8
        // Sem peças criadas:
        // Saída esperada: Nenhuma peça criada.
        if (pecas.isEmpty()) {
            System.out.println("Nenhuma peça criada.");
            return;
        }
        for (int i = 0; i < pecas.size(); i++) {
            System.out.println((i + 1) + " - " + descrever(pecas.get(i)));
        }
    }

    static void verificarMovimento() {
        // Entrada: peça "1" (Torre branca em a1), destino "a5"
        // Saída esperada: Torre (branca) em a1 -> a5: movimento válido? true
        // Entrada: peça "1", destino "b3"
        // Saída esperada: Torre (branca) em a1 -> b3: movimento válido? false
        // Entrada: peça "9" (inexistente) ou texto
        // Saída esperada: Peça inexistente.
        Peca peca = escolherPeca();
        if (peca == null) {
            return;
        }
        Posicao destino = lerPosicao("Destino (ex: e4): ");
        if (destino == null) {
            return;
        }
        System.out.println(descrever(peca) + " -> " + destino + ": movimento válido? " + peca.movimentoValido(destino));
    }

    static void moverPeca() {
        // Entrada: peça "1" (Torre branca em a1), destino "a5"
        // Saída esperada: Movimento realizado: Torre (branca) agora em a5.
        // Entrada: peça "1" (agora em a5), destino "b3"
        // Saída esperada: Movimento inválido: Torre (branca) em a5 não se move.
        Peca peca = escolherPeca();
        if (peca == null) {
            return;
        }
        Posicao destino = lerPosicao("Destino (ex: e4): ");
        if (destino == null) {
            return;
        }
        if (peca.mover(destino)) {
            System.out.println("Movimento realizado: " + descrever(peca).replace(" em ", " agora em ") + ".");
        } else {
            System.out.println("Movimento inválido: " + descrever(peca) + " não se move.");
        }
    }

    static void testarDestino() {
        // Com Torre (branca) em a1, Cavalo (preta) em b8 e Peao (branca) em e2 criadas:
        // Entrada: destino "a5"
        // Saída esperada:
        // 1 - Torre (branca) em a1 -> a5: true
        // 2 - Cavalo (preta) em b8 -> a5: false
        // 3 - Peao (branca) em e2 -> a5: false
        if (pecas.isEmpty()) {
            System.out.println("Nenhuma peça criada.");
            return;
        }
        Posicao destino = lerPosicao("Destino (ex: e4): ");
        if (destino == null) {
            return;
        }
        for (int i = 0; i < pecas.size(); i++) {
            Peca p = pecas.get(i);
            System.out.println((i + 1) + " - " + descrever(p) + " -> " + destino + ": " + p.movimentoValido(destino));
        }
    }

    static Peca escolherPeca() {
        if (pecas.isEmpty()) {
            System.out.println("Nenhuma peça criada.");
            return null;
        }
        listarPecas();
        String texto = lerTexto("Número da peça: ");
        try {
            int numero = Integer.parseInt(texto);
            if (numero >= 1 && numero <= pecas.size()) {
                return pecas.get(numero - 1);
            }
        } catch (NumberFormatException e) {
        }
        System.out.println("Peça inexistente.");
        return null;
    }

    static String descrever(Peca peca) {
        return peca.getClass().getSimpleName() + " (" + peca.getCor() + ") em " + peca.getPosicao();
    }

    // ---------- Tabuleiro (opcional) ----------

    static void menuTabuleiro() {
        boolean voltar = false;
        while (!voltar) {
            System.out.println();
            System.out.println("=== Tabuleiro ===");
            System.out.println("1 - Imprimir tabuleiro");
            System.out.println("2 - Simular movimento (mostra o tabuleiro após o movimento, sem alterá-lo)");
            System.out.println("3 - Executar movimento (altera o tabuleiro)");
            System.out.println("4 - Reiniciar tabuleiro");
            System.out.println("0 - Voltar");

            switch (lerTexto("Opção: ")) {
                case "1":
                    // Entrada: 1
                    // Saída esperada: tabuleiro inicial, brancas embaixo (linhas 1 e 2) e pretas em cima (7 e 8)
                    //    a  b  c  d  e  f  g  h
                    // 8  ♜  ♞  ♝  ♛  ♚  ♝  ♞  ♜
                    // 7  ♟  ♟  ♟  ♟  ♟  ♟  ♟  ♟
                    // 6  .  .  .  .  .  .  .  .
                    // 5  .  .  .  .  .  .  .  .
                    // 4  .  .  .  .  .  .  .  .
                    // 3  .  .  .  .  .  .  .  .
                    // 2  ♙  ♙  ♙  ♙  ♙  ♙  ♙  ♙
                    // 1  ♖  ♘  ♗  ♕  ♔  ♗  ♘  ♖
                    //    a  b  c  d  e  f  g  h
                    tabuleiro.imprimir();
                    break;
                case "2":
                    simularMovimento();
                    break;
                case "3":
                    executarMovimento();
                    break;
                case "4":
                    // Entrada: 4
                    // Saída esperada: Tabuleiro reiniciado.
                    tabuleiro = new Tabuleiro();
                    System.out.println("Tabuleiro reiniciado.");
                    break;
                case "0":
                    voltar = true;
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        }
    }

    static void simularMovimento() {
        // Entrada: origem "e2", destino "e3"
        // Saída esperada:
        // Peao (branca) em e2 -> e3: movimento válido? true
        // Tabuleiro após o movimento:
        //    a  b  c  d  e  f  g  h
        // 8  ♜  ♞  ♝  ♛  ♚  ♝  ♞  ♜
        // 7  ♟  ♟  ♟  ♟  ♟  ♟  ♟  ♟
        // 6  .  .  .  .  .  .  .  .
        // 5  .  .  .  .  .  .  .  .
        // 4  .  .  .  .  .  .  .  .
        // 3  .  .  .  .  ♙  .  .  .
        // 2  ♙  ♙  ♙  ♙  .  ♙  ♙  ♙
        // 1  ♖  ♘  ♗  ♕  ♔  ♗  ♘  ♖
        //    a  b  c  d  e  f  g  h
        // (o tabuleiro real continua com o peão em e2)
        // Entrada: origem "e2", destino "e4"
        // Saída esperada:
        // Peao (branca) em e2 -> e4: movimento válido? false
        // Movimento inválido: o tabuleiro permanece igual.
        // Entrada: origem "e4" (casa vazia)
        // Saída esperada: Não há peça em e4.
        Posicao origem = lerPosicao("Origem (ex: e2): ");
        if (origem == null) {
            return;
        }
        Peca peca = tabuleiro.getPeca(origem);
        if (peca == null) {
            System.out.println("Não há peça em " + origem + ".");
            return;
        }
        Posicao destino = lerPosicao("Destino (ex: e4): ");
        if (destino == null) {
            return;
        }
        boolean valido = peca.movimentoValido(destino);
        System.out.println(descrever(peca) + " -> " + destino + ": movimento válido? " + valido);
        if (valido) {
            System.out.println("Tabuleiro após o movimento:");
            tabuleiro.imprimirAposMovimento(origem, destino);
        } else {
            System.out.println("Movimento inválido: o tabuleiro permanece igual.");
        }
    }

    static void executarMovimento() {
        // Entrada: origem "e2", destino "e3"
        // Saída esperada: Movimento realizado: Peao (branca) agora em e3.
        // seguido do tabuleiro com o peão em e3 (a opção 1 mostra o mesmo tabuleiro depois)
        // Entrada: origem "e2" (agora vazia)
        // Saída esperada: Não há peça em e2.
        // Entrada: origem "a1", destino "b3" (Torre)
        // Saída esperada: Movimento inválido: Torre (branca) em a1 não se move.
        Posicao origem = lerPosicao("Origem (ex: e2): ");
        if (origem == null) {
            return;
        }
        Peca peca = tabuleiro.getPeca(origem);
        if (peca == null) {
            System.out.println("Não há peça em " + origem + ".");
            return;
        }
        Posicao destino = lerPosicao("Destino (ex: e4): ");
        if (destino == null) {
            return;
        }
        if (tabuleiro.mover(origem, destino)) {
            System.out.println("Movimento realizado: " + descrever(peca).replace(" em ", " agora em ") + ".");
            tabuleiro.imprimir();
        } else {
            System.out.println("Movimento inválido: " + descrever(peca) + " não se move.");
        }
    }

    // ---------- Leitura de dados ----------

    static String lerTexto(String mensagem) {
        System.out.print(mensagem);
        if (!sc.hasNextLine()) {
            System.out.println("\nEntrada encerrada.");
            System.exit(0);
        }
        return sc.nextLine().trim().toLowerCase();
    }

    static Posicao lerPosicao(String mensagem) {
        Posicao posicao = Posicao.deNotacao(lerTexto(mensagem));
        if (posicao == null) {
            System.out.println("Posição inválida: use letra de a a h e número de 1 a 8 (ex: e2).");
        }
        return posicao;
    }
}