package exercicios.pagamento;

public class Boleto extends Pagamento {
    public Boleto(double valor) {
        super(valor);
    }

    double taxa = valor * 0.01;

    @Override
    public void confirmarPagamento() {
        System.out.printf("Boleto de R$%.2f gerado com sucesso! (Taxa: R$%.2f)%n", valor, taxa);
    }
}
