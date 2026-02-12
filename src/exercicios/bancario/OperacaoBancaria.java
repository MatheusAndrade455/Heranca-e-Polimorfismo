package exercicios.bancario;

interface AcaoBancaria {
    void executar();
}

public abstract class OperacaoBancaria implements AcaoBancaria {
    double valor;

    public OperacaoBancaria(double valor) {
        this.valor = valor;
    }
}


