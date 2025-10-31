public class Banco {
    String nome;
    double saldo;

    public Banco(String nome) {
        this.nome = nome;
        this.saldo = 0;
    }

    public void depositar(double valor) {
        this.saldo += valor;
    }
    public void sacar(double valor) {
        this.saldo -= valor;
    }
    public double verSaldo() {
        return this.saldo;
    }
}
