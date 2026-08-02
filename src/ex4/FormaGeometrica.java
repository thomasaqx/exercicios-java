package ex4;

public abstract class FormaGeometrica {
    protected String nome;

    public FormaGeometrica(String nome) {
        this.nome = nome;
    }

    public abstract double calcularArea();

    public abstract double calcularPerimetro();

    public String exibirInfo(){
        return "==" + this.nome + "==";
    }
}
