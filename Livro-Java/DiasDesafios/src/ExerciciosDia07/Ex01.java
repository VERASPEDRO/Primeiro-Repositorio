package ExerciciosDia07;

import java.util.Scanner;

public class Ex01 {
    public static void main(String[] args) {
        //Exercícios
        //1.
        //Crie um programa que leia a idade e apresente o resultado de idade >= 18.

        Scanner entrada = new Scanner(System.in);
        System.out.println("Qual e sua idade ?");

        int idade = entrada.nextInt();

        boolean maiorDeIdade = idade >= 18;
        System.out.println(maiorDeIdade);
    }
}
