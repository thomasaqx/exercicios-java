import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        //Exercício  1:
        List<Double> notas = new ArrayList<>(List.of(6.1, 7.5, 8.9, 9.1, 10.0));

        double soma = 0;
        int posicao = 0;

        for (int i = 0; i < notas.size(); i++) {
            posicao = i + 1;
            System.out.println("A nota do aluno " + posicao + " é: " + notas.get(i));
        }

        for (Double oNotas : notas) {
            soma += oNotas;
        }
        System.out.println("O total das notas é: " + soma);
        double media = soma / notas.size();
        System.out.println("A média das notas é: " + media);

        if (media >= 7.0) {
            System.out.println("A notas estão acima da média");
        } else {
            System.out.println("As notas estão abaixo da média");
        }
        scanner.close();
    }
}