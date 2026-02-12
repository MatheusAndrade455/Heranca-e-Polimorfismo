package exercicios.mensagem;

public class Sms extends Mensagem {

    public Sms(String destinatario, String mensagem) {
        super(destinatario, mensagem);  // Chama o construtor da classe base (Midia)
    }

    @Override
    public void enviar() {
        System.out.println("\nEnviando SMS para: " + destinatario);
        System.out.println("Mensagem: " + mensagem);
    }
}
