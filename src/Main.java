import ex5.Boleto;
import ex5.CartaoCredito;
import ex5.FormaPagamento;
import ex5.Pix;
import ex6.Calculadora;
import ex6.DivisaoPorZeroException;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        try {
            System.out.println("Digite o primeiro número:");
            double primeiroNumero = scanner.nextDouble();

            System.out.println("Digite o segundo número:");
            double segundoNumero = scanner.nextDouble();

            double resultado = Calculadora.dividir(primeiroNumero, segundoNumero);
            System.out.printf("\nResultado: %.1f / %.1f = %.2f\n",
                    primeiroNumero, segundoNumero, resultado);
        } catch (DivisaoPorZeroException e) {
            System.out.println(e.getMessage());
        } finally {
            System.out.println("Operação finalizada");
            scanner.close();
        }
    }
}
