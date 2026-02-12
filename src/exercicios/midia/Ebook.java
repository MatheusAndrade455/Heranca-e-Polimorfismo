package exercicios.midia;

public class Ebook extends Midia {
    String formato;

    // Construtor da classe Ebook
    public Ebook(String titulo, int ano, String formato) {
        super(titulo, ano);  // Chama o construtor da classe base (Midia)
        this.formato = formato;
    }

    @Override
    public void exibirInfo() {
        System.out.println("Código: LIB-" + titulo.substring(0, 3) + ano + " | Ebook: " + titulo + " | Formato: " + formato);
    }
}
