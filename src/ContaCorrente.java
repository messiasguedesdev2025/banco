

public class ContaCorrente extends Conta implements Tributavel {

    public ContaCorrente(int agencia, int numero, double saldoInicial) {
        super(agencia, numero, saldoInicial);
    }

    @Override
    public boolean sacar(double valor) {
        double taxa = 0.10; // pequena taxa por operação
        double valorTotal = valor + taxa;
        if (valorTotal <= saldo) {
            saldo -= valorTotal;
            System.out.println("Saque de R$" + valor + " com taxa de R$" + taxa + " realizado.");
            return true;
        } else {
            System.out.println("Saldo insuficiente para saque com taxa.");
            return false;
        }
    }

    @Override
    public double getValorImposto() {
        return this.getSaldo() * 0.01; // 1% do saldo
    }
}
