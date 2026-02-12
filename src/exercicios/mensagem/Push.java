package exercicios.mensagem;

public class Push extends Mensagem {
    String titulo;

    public Push(String destinatario, String mensagem, String titulo) {
        super(destinatario, mensagem);  // Chama o construtor da classe base (Midia)
        this.titulo = titulo;
    }

    @Override
    public void enviar() {
        System.out.println("\nEnviando Push para: " + destinatario);
        System.out.println("Titulo: " + titulo);
        System.out.println("Conteudo: " + mensagem);
    }
}
