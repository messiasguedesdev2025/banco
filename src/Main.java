public class Main {
    public static void main(String[] args) {
        // Criação de clientes
        Cliente cliente1 = new Cliente("Ana Silva", "123.456.789-00");

        // Criação de contas
        ContaCorrente cc = new ContaCorrente(1001, 12345, 1000.0);
        ContaPoupanca cp = new ContaPoupanca(1001, 67890, 2000.0);

        // Associação (Composição)
        cliente1.adicionarConta(cc);
        cliente1.adicionarConta(cp);

        // Operações
        cc.depositar(500);
        cc.sacar(200);
        cp.sacar(100);
        cc.transferir(300, cp);

        // Exibição das contas
        cliente1.listarContas();

        // Demonstração da interface Tributavel
        CalculadorDeImpostos calculadora = new CalculadorDeImpostos();
        calculadora.calcular(cc); // ContaCorrente paga imposto

        // cp não é tributável
        System.out.println("Conta Poupança é isenta de imposto.");
    }
}
