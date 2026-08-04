package ex6;

public class Calculadora {
    public static double dividir(double a, double b) throws DivisaoPorZeroException {
        if (b == 0) {
            throw new DivisaoPorZeroException("Erro: Não é possível dividir por zero!\n");
        } else {
            return a / b;
        }
    }
}
