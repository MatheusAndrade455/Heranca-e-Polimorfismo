package exercicios.midia;

public abstract class Midia {
    String titulo;
    int ano;

    public Midia(String titulo, int ano) {
        this.titulo = titulo;
        this.ano = ano;
    }

    public abstract void exibirInfo();
}


