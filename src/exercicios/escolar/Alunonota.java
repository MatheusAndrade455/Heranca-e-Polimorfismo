package exercicios.escolar;

public class Alunonota extends Escolar {
    double nota;

    public Alunonota(String nome, int idade, double nota) {
        super(nome, idade);
        this.nota = nota;
    }

    public void exibirDados() {
        System.out.println("Aluno: " + nome + " - Idade: " + idade + " - Nota: " + nota);
    }
}