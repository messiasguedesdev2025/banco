public class CalculadorDeImpostos {

    public void calcular(Tributavel t) {
        double valor = t.getValorImposto();
        System.out.println("Valor do imposto a pagar: R$" + valor);
    }
}
