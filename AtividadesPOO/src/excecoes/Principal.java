package excecoes;

public class Principal {

    public static void main(String[] args) {
        ContaBancaria conta1 = new ContaBancaria("Conta 1", 1000.00);
        ContaBancaria conta2 = new ContaBancaria("Conta 2", 500.00);

        // depositar so lanca IllegalArgumentException, que e nao verificada
        try {
            conta1.depositar(500);
            System.out.println("Deposito de 500,00: sucesso");
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }

        try {
            conta1.sacar(200);
            System.out.println("Saque de 200,00: sucesso");
        } catch (SaldoInsuficienteException e) {
            System.out.println("Erro: " + e.getMessage());
            System.out.printf("Saldo: %.2f | Valor: %.2f | Diferenca: %.2f%n", e.obterSaldo(), e.obterValor(), e.obterDiferenca());
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }

        try {
            conta1.sacar(2000);
            System.out.println("Saque de 2000,00: sucesso");
        } catch (SaldoInsuficienteException e) {
            System.out.println("Exceção: " + e.getMessage());
            System.out.printf("Saldo: %.2f | Valor: %.2f | Diferenca: %.2f%n", e.obterSaldo(), e.obterValor(), e.obterDiferenca());
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }

        try {
            conta1.depositar(-100);
            System.out.println("Deposito de -100,00: sucesso");
        } catch (IllegalArgumentException e) {
            System.out.println("Exceção: " + e.getMessage());
        }

        try {
            conta1.transferir(conta2, 300);
            System.out.println("Transferencia de 300,00: sucesso");
        } catch (SaldoInsuficienteException e) {
            System.out.println("Exceção: " + e.getMessage());
            System.out.printf("Saldo: %.2f | Valor: %.2f | Diferenca: %.2f%n", e.obterSaldo(), e.obterValor(), e.obterDiferenca());
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }

        try {
            conta1.transferir(conta2, 5000);
            System.out.println("Transferencia de 5000,00: sucesso");
        } catch (SaldoInsuficienteException e) {
            System.out.println("Exceção: " + e.getMessage());
            System.out.printf("Saldo: %.2f | Valor: %.2f | Diferenca: %.2f%n", e.obterSaldo(), e.obterValor(), e.obterDiferenca());
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }

        try {
            conta1.transferir(null, 100);
            System.out.println("Transferencia para conta nula: sucesso");
        } catch (SaldoInsuficienteException e) {
            System.out.println("Exceção: " + e.getMessage());
            System.out.printf("Saldo: %.2f | Valor: %.2f | Diferenca: %.2f%n", e.obterSaldo(), e.obterValor(), e.obterDiferenca());
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }

        System.out.printf("%nSaldo final Conta 1: R$ %.2f%n", conta1.getSaldo());
        System.out.printf("Saldo final Conta 2: R$ %.2f%n", conta2.getSaldo());
    }
}
