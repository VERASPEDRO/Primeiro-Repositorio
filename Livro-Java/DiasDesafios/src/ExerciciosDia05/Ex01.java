package ExerciciosDia05;

import java.util.Scanner;

public class Ex01 {
    public static void main(String[] args) {




    ///   1. Crie um programa que leia dois números e apresente a soma.
    Scanner entrada01= new Scanner(System.in);
        System.out.printf("Digite um numero: ");
    double numero01 = Double.parseDouble(entrada01.nextLine());
        System.out.print("Digite o Segundo numero: ");
    double numero02 = Double.parseDouble(entrada01.nextLine());
        System.out.println("A soma dos dois numero é " + (numero01 + numero02) );

        entrada01.close();

}
}
