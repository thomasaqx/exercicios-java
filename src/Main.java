

import ex2.ContaBancaria;
import ex3.Aluno;
import ex3.Professor;
import ex4.Circulo;
import ex4.FormaGeometrica;
import ex4.Retangulo;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        List<FormaGeometrica> lista = new ArrayList<>();
        lista.add(new Retangulo("RETÂNGULO", 2.5, 3.5));
        lista.add(new Retangulo("RETÂNGULO", 4.5, 5.5));
        lista.add(new Circulo("CIRCULO", 8));

        for (FormaGeometrica fg : lista) {
            System.out.println(fg.exibirInfo());
        }
    }
}
