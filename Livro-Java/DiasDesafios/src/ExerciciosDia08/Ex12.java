package ExerciciosDia08;

import java.util.Scanner;

public class Ex12 {
    public static void main(String[] args) {
        //12. Crie um programa que leia um número e informe se ele é par ou ímpar.

        Scanner entrada = new Scanner(System.in);

        System.out.println("Digite um mumero ");

        int numero = Integer.parseInt(entrada.nextLine());

        int resto =  numero % 2;

        if (resto == 0) {
            System.out.println(numero + " par");
        }else{
            System.out.println(numero + " impar");
        }
        entrada.close();

    }
}
