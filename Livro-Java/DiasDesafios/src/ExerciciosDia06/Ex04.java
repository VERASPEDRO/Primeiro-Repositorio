package ExerciciosDia06;

import java.util.Scanner;

public class Ex04 {
    public static void main(String[] args) {
     //4. Crie um programa que leia três preços, acumule todos em uma variável total usando
        // += e apresente o resultado.

   Scanner entrada = new Scanner(System.in);

        System.out.print("Digite o primeiro Preço");
        double valor01 = entrada.nextDouble();
        System.out.print("Digite o segundo Preço");
        double valor02 = entrada.nextDouble();
        System.out.print("Digite o terceiro Preço");
        double valor03 = entrada.nextDouble();

        double total = 0;
        total += valor01;
        total += valor02;
        total += valor03;



        System.out.printf("O Total dos 3 preços é: R$ %.2f%n  " , total);


        entrada.close();
    }
}
