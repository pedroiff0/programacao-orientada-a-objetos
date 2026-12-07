package introducao;

class ContaBancaria {
    String numero;
    String titular;
    double saldo;

    ContaBancaria(String numero) {
        this.numero = numero;
        this.titular = "Pedro";
        this.saldo = 0.0;
    }

    ContaBancaria(String numero, String titular, double saldo) {
        this.numero = numero;
        this.titular = titular;
        this.saldo = saldo;
    }

    void sacar(double valor) {
        saldo -= valor;
    }

    void depositar(double valor) {
        saldo += valor;
    }

    void transferir(ContaBancaria destino, double valor) {
        sacar(valor);
        destino.depositar(valor);

    }
}
