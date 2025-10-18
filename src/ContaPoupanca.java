

public class ContaPoupanca extends Conta {

    public ContaPoupanca(int agencia, int numero, double saldoInicial) {
        super(agencia, numero, saldoInicial);
    }

    // Não cobra taxa no saque (polimorfismo)
    @Override
    public boolean sacar(double valor) {
        if (valor <= saldo) {
            saldo -= valor;
            System.out.println("Saque de R$" + valor + " realizado sem taxa (Poupança).");
            return true;
        } else {
            System.out.println("Saldo insuficiente para saque.");
            return false;
        }
    }
}
