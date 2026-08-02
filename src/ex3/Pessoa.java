package ex3;

public class Pessoa {
    private String nome;
    private int idade;

    public Pessoa(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
    }

    public String exibirInfo(){
        return "Nome: " + this.nome + "\n"
                + "Idade: " + this.idade;
    }
}
