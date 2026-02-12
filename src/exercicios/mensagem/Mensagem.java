package exercicios.mensagem;

public abstract class Mensagem {
    String destinatario;
    String mensagem;

    public Mensagem(String destinatario, String mensagem) {
        this.destinatario = destinatario;
        this.mensagem = mensagem;
    }

    public abstract void enviar();
}


