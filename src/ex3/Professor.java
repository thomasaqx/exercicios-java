package ex3;

public class Professor extends Pessoa {
    private String disciplina;

    public Professor(String nome, int idade, String disciplina) {
        super(nome, idade);
        this.disciplina = disciplina;
    }

    @Override
    public String exibirInfo() {
        return super.exibirInfo() + "\n"
                + "Disciplina: " + this.disciplina;
    }
}
