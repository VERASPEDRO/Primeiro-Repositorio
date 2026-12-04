package ExerciciosDia07;

import java.util.Scanner;

public class Ex10 {
    public static void main(String[] args) {
        //10. Crie um programa que leia dois textos e apresente se eles são diferentes, usando equals
        //e o operador !.
        Scanner entrada = new Scanner(System.in);

        System.out.println("Digite um nome: ");
        String nome01 = entrada.nextLine();
        System.out.println("Digite um nome: ");
        String nome02 = entrada.nextLine();

        //outra forma
        //boolean textoDiferentes = !nome01.equals(nome02);
        //System.out.println("os textos são diferentes ? " + textoDiferentes);

        boolean textoDiferentes = nome01.equals(nome02);
        System.out.println("os textos são diferentes ? " + !textoDiferentes);
        entrada.close();
    }
}
