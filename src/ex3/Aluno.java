package ex3;

public class Aluno extends Pessoa {
    private String matricula;

    public Aluno(String nome, int idade, String matricula) {
        super(nome, idade);
        this.matricula = matricula;
    }

    @Override
    public String exibirInfo() {
        return super.exibirInfo() + "\n"
                + "Matricula: " + this.matricula;
    }
}
