package ExerciciosDia13;

import java.util.Scanner;

public class Ex03 {
    //Crie um programa que leia números até o usuário digitar 0 e apresente a soma de todos.

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        int numero = -1;
        int soma = 0;
        System.out.println("Digite um numero ou finalize com '0'");
        while (numero != 0) {
            numero = entrada.nextInt();
            soma += numero;
        }

        System.out.println("Soma total: " + soma);

        entrada.close();
    }
}
