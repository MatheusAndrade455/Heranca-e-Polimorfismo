package exercicios;

public class Sobrecarga {

    public void enviarMensagem(String mensagem) {
        System.out.println("Mensagem enviada para todos: " + mensagem);
    }

    public void enviarMensagem(String pessoa, String mensagem) {
        System.out.println("Mensagem para " + pessoa + ": " + mensagem);
    }

    public void enviarMensagem(String pessoa, String mensagem, int quantidade) {
        for (int i = 0; i < quantidade; i++) {
            System.out.println("Mensagem para " + pessoa + ": " + mensagem);
        }
    }
}
