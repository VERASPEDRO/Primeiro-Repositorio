package ExerciciosDia07;

import java.util.Scanner;

public class Ex04 {
    public static void main(String[] args) {
        //4. Crie um programa que leia três números e apresente true se pelo menos um deles for
        //negativo.
        Scanner entrada = new Scanner(System.in);
        System.out.print("Digite o primeiro numero: ");

        double numero01 = entrada.nextDouble();
        System.out.print("Digite o segundo numero: ");

        double numero02 = entrada.nextDouble();
        System.out.print("Digite o terceiro numero: ");

        double numero03 = entrada.nextDouble();

        boolean resultado = numero01 <= 0  || numero02 <= 0 || numero03 <= 0;




        entrada.close();

    }
}
