

import ex2.ContaBancaria;
import ex3.Aluno;
import ex3.Professor;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Aluno aluno1 = new Aluno("Thomas", 23, "123456");
        Professor professor = new Professor("prof", 47, "Java");

        System.out.println("ALUNO");
        System.out.println(aluno1.exibirInfo());
        System.out.println("\n");
        System.out.println("PROFESSOR");
        System.out.println(professor.exibirInfo());


    }
}