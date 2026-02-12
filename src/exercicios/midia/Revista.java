package exercicios.midia;

public class Revista extends Midia {
    int edicao;

    // Construtor da classe Revista
    public Revista(String titulo, int ano, int edicao) {
        super(titulo, ano);  // Chama o construtor da classe base (Midia)
        this.edicao = edicao;
    }

    @Override
    public void exibirInfo() {
        System.out.println("Código: LIB-" + titulo.substring(0, 3) + ano + " | Revista: " + titulo + " | Edição: " + edicao);
    }
}
