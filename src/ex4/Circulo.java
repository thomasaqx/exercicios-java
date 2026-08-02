package ex4;

public class Circulo extends FormaGeometrica{
    private double raio;

    public Circulo(String nome, double raio) {
        super(nome);
        this.raio = raio;
    }

    @Override
    public double calcularArea() {
        return  Math.PI * raio * raio;
    }

    @Override
    public double calcularPerimetro() {
        return 2 * Math.PI * raio;
    }

    @Override
    public String exibirInfo() {
        return super.exibirInfo() + "\n"
                + "Área: " + calcularArea() + "m²" + "\n"
                + "Perímetro " + calcularPerimetro() + "m";
    }
}
