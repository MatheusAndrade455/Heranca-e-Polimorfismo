package exercicios.midia;

public class Livro extends Midia {
    String autor;

    // Construtor da classe Livro
    public Livro(String titulo, int ano, String autor) {
        super(titulo, ano);  // Chama o construtor da classe base (Midia)
        this.autor = autor;
    }

    @Override
    public void exibirInfo() {
        System.out.println("Código: LIB-" + titulo.substring(0, 3) + ano + " | Livro: " + titulo + " | Autor: " + autor);
    }
}
