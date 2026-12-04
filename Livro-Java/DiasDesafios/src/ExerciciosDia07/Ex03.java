package ExerciciosDia07;

import java.util.Scanner;

public class Ex03 {
    public static void main(String[] args) {

        //3. Crie um programa que leia um número e apresente se ele é par, usando % e ==.

        Scanner entrada = new Scanner(System.in);
        System.out.print("Digite um numero ? ");
        double numero = entrada.nextDouble();

        boolean ehpar = numero % 2 == 0;
        System.out.println("O numero e par ? " + ehpar);

        entrada.close();
    }
}
