
import ex2.Calculadora;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Calculadora calculadora = new Calculadora();

        System.out.println("Escolha a operação (+, -, *, /): *");
        char operacao = scanner.next().charAt(0);


        System.out.println("Digite o número A para realizar a operação");
        double a = scanner.nextDouble();
        System.out.println("Digite o número B para realizar a operação");
        double b = scanner.nextDouble();

        switch (operacao) {
            case '+':
                double soma = calculadora.somar(a, b);
                System.out.println("resultado: " + a + " + " + b + " = " + soma);
                break;
            case '-':
                double subtracao = calculadora.subtrair(a, b);
                System.out.println("resultado: " + a + " - " + b + " = " + subtracao);
                break;
            case '*':
                double multiplicacao = calculadora.multiplicar(a, b);
                System.out.println("resultado: " + a + " * " + b + " = " + multiplicacao);
                break;
            case '/':
                double divisao = calculadora.dividir(a, b);
                System.out.println("resultado: " + a + " / " + b + " = " + divisao);
                break;
            default:
                System.out.println("opção inválida");
        }
    }
}