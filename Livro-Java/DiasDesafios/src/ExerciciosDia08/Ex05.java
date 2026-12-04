package ExerciciosDia08;

import java.util.Scanner;

public class Ex05 {
    public static void main(String[] args) {
        //5. Crie um programa que leia um número de 1 a 7 e apresente o dia da semana
        //correspondente usando if/else if.
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite um numero de 1 a 7");
        double numero = Double.parseDouble(sc.nextLine());

        if (numero == 1) {
            System.out.println("SEGUNDA");
        } else if (numero == 2) {
            System.out.println("TERÇA");
        } else if (numero == 3) {
            System.out.println("QUARTA-FEIRA");
        } else if (numero == 4) {
            System.out.println("QUINTA-FEIRA");
        } else if (numero == 5) {
            System.out.println("SEXTA-FEIRA");
        } else if (numero == 6) {
            System.out.println("SABADO");
        } else if (numero == 7) {
            System.out.println("DOMINGO");
        } else{
            System.out.println("Numero incorreto");


    }

        sc.close();
    }
}
