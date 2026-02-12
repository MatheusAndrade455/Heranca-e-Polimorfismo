package exercicios.mensagem;

public class Email extends Mensagem {
    String assunto;

    public Email(String destinatario, String mensagem, String assunto) {
        super(destinatario, mensagem);  // Chama o construtor da classe base (Midia)
        this.assunto = assunto;
    }

    @Override
    public void enviar() {
        System.out.println("\nEnviando Email para: " + destinatario);
        System.out.println("Assunto: " + assunto);
        System.out.println("Corpo: " + mensagem);
    }
}
