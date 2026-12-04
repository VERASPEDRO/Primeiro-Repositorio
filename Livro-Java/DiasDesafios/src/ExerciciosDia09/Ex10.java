package ExerciciosDia09;

import java.util.Scanner;

public class Ex10 {
    public static void main(String[] args) {
        ///10. Crie um programa que leia um número de 1 a 4 e apresente a estação do ano
        /// correspondente.
        Scanner entrada =  new Scanner(System.in);

        System.out.println("Infome um numero de 1 a 4 : ");
        int numero  = Integer.parseInt(entrada.nextLine());
        switch (numero){
            case 1 -> System.out.println("verão");
            case 2 -> System.out.println("Outuno");
            case 3 -> System.out.println("Inverno");
            case 4 -> System.out.println("Primavera");
            default -> System.out.println("Numero incorreto");
        }
entrada.close();

    }
}
