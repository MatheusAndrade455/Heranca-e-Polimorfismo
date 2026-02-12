package exercicios.pagamento;

public class Cartao extends Pagamento {
    public Cartao(double valor) {
        super(valor);
    }

    double taxa = valor * 0.03;

    @Override
    public void confirmarPagamento() {
        System.out.printf("Pagamento de R$%.2f confirmado no cartão de credito! (Taxa: R$%.2f)%n", valor, taxa);
    }
}
