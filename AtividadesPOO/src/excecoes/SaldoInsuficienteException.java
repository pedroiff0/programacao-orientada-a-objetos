package excecoes;

public class SaldoInsuficienteException extends Exception {

    private final double saldo;
    private final double valor;
    private final double diferenca;

    public SaldoInsuficienteException(double saldo, double valor) {
        super(String.format("Saldo insuficiente: saldo R$ %.2f, valor R$ %.2f", saldo, valor));
        this.saldo = saldo;
        this.valor = valor;
        this.diferenca = valor - saldo;
    }

    public double obterSaldo() {
        return saldo;
    }

    public double obterValor() {
        return valor;
    }

    public double obterDiferenca() {
        return diferenca;
    }
}
