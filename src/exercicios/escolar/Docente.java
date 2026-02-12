package exercicios.escolar;

public class Docente extends Escolar {
    String disciplina;

    public Docente(String nome, int idade, String disciplina) {
        super(nome, idade);
        this.disciplina = disciplina;
    }

    public void exibirDados() {
        System.out.println("Docente: " + nome + " - Idade: " + idade + " - Disciplina: " + disciplina);
    }
}