package ExerciciosDia09;

import java.util.Scanner;

public class Ex04 {
    public static void main(String[] args) {
        //04. Crie um programa que leia um número de 1 a 5 e apresente a avaliação correspondente,
        //de “Péssimo” até “Excelente”.
        Scanner entrada = new Scanner(System.in);

        System.out.println("Digite um numero de 1 a 5 ");
        int numero =  Integer.parseInt(entrada.nextLine());

        switch (numero) {
            case 1 -> System.out.println("Péssimo");
            case 2 -> System.out.println("Ruim");
            case 3 -> System.out.println("Regular");
            case 4 -> System.out.println("Bom");
            case 5 -> System.out.println("Excelente");
            default -> System.out.println("Número inválido");

        }
        entrada.close();

    }
}
