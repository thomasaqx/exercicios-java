package ex4;

public class Retangulo extends FormaGeometrica {
    private double largura;
    private double altura;


    public Retangulo(String nome, double largura, double altura) {
        super(nome);
        this.largura = largura;
        this.altura = altura;
    }

    @Override
    public double calcularArea() {
        return largura * altura;
    }

    @Override
    public double calcularPerimetro() {
        return 2 * (largura + altura);
    }

    @Override
    public String exibirInfo() {
        return super.exibirInfo() + "\n"
                + "Área: " + calcularArea() + "m²" + "\n"
                + "Perímetro: " + calcularPerimetro() + "m"+ "\n";
    }
}
