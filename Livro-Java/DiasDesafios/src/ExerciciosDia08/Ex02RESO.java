package ExerciciosDia08;

import java.util.Scanner;

public class Ex02RESO {
    public static void main(String[] args) {
        //2) Crie um programa que leia dois números e apresente o maior deles.
        Scanner entrada = new Scanner(System.in);

        System.out.println("Digite o primeiro numero: ");
        int a = Integer.parseInt(entrada.nextLine());

        System.out.println("Digite o segundo numero: ");
        int b = Integer.parseInt(entrada.nextLine());

        if (a > b) {
            System.out.println("O maior é: " + a);
        }else if (b > a) {
            System.out.println("O maior é: " + b);
        }else {
            System.out.println("os numero são iguais.");
        }
        entrada.close();
    }
}
