package ExerciciosDia13;

import java.util.Scanner;

public class Ex07 {
    public static void main(String[] args) {
        ////Crie um programa que leia um número e apresente a soma de todos os números de 1 até
        /// ele.
        Scanner entrada = new Scanner(System.in);
        double numero = Double.parseDouble(entrada.nextLine());

        double contador =1;

        double soma = 0;

        while (contador <= numero){

            soma += contador;

            contador ++;
            System.out.println(soma);
        }

        entrada.close();

    }
}
