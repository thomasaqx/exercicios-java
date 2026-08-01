
import ex3.ContaBancaria;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ContaBancaria contaTeste = new ContaBancaria();

        contaTeste.setTitular("Thomas");
        contaTeste.setNumeroConta("12234");

        contaTeste.depositar(100.0);
        contaTeste.depositar(50);

        contaTeste.sacar(10);
        contaTeste.sacar(10000);

        System.out.println(contaTeste.exibirDados());
    }
}