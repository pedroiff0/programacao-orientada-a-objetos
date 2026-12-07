package excecoes;

public class Principal {

    public static void main(String[] args) {
        ContaBancaria conta1 = new ContaBancaria("Conta 1", 1000.00);
        ContaBancaria conta2 = new ContaBancaria("Conta 2", 500.00);

        executar("Conta 1 deposita R$ 500,00", () -> conta1.depositar(500));
        executar("Conta 1 saca R$ 200,00", () -> conta1.sacar(200));
        executar("Conta 1 saca R$ 2.000,00", () -> conta1.sacar(2000));
        executar("Conta 1 deposita R$ -100,00", () -> conta1.depositar(-100));
        executar("Conta 1 transfere R$ 300,00 para Conta 2", () -> conta1.transferir(conta2, 300));
        executar("Conta 1 transfere R$ 5.000,00 para Conta 2", () -> conta1.transferir(conta2, 5000));
        executar("Conta 1 transfere R$ 100,00 para conta nula", () -> conta1.transferir(null, 100));

        System.out.printf("%nSaldo final Conta 1: R$ %.2f%n", conta1.getSaldo());
        System.out.printf("Saldo final Conta 2: R$ %.2f%n", conta2.getSaldo());
    }

    @FunctionalInterface
    interface Operacao {
        void executar() throws SaldoInsuficienteException;
    }

    private static void executar(String descricao, Operacao operacao) {
        try {
            operacao.executar();
            System.out.println(descricao + " -> sucesso");
        } catch (SaldoInsuficienteException e) {
            System.out.println(descricao + " -> erro: " + e.getMessage());
            System.out.printf("   saldo disponível: R$ %.2f | valor solicitado: R$ %.2f | diferença: R$ %.2f%n",
                    e.obterSaldo(), e.obterValor(), e.obterDiferenca());
        } catch (IllegalArgumentException e) {
            System.out.println(descricao + " -> erro: " + e.getMessage());
        }
    }
}
