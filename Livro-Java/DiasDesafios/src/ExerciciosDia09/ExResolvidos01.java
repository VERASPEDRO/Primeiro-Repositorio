package ExerciciosDia09;

import java.util.Scanner;

public class ExResolvidos01 {
    public static void main(String[] args) {
    //1) Crie um programa que leia um número de 1 a 7 e apresente o dia da semana.
        Scanner entrada = new Scanner(System.in);

        System.out.println("Digite um numero de 1 a 7: ");
        int dia  = Integer.parseInt(entrada.nextLine());

        switch (dia) {
            case 1 -> System.out.println("Domingo");
            case 2 -> System.out.println("Segunda feira");
            case 3 -> System.out.println("Terça");
            case 4 -> System.out.println("Quarta feira");
            case 5 -> System.out.println("Quinta-Feira");
            case 6 -> System.out.println("Sexta-feira");
            case 7 -> System.out.println( "Sabado");
            default -> System.out.println("Numero invalidos");
        }
        entrada.close();
    }
}
