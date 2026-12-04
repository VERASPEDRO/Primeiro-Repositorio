package ExerciciosDia14;

import java.util.Scanner;

public class Ex04 {
    //04.Crie um programa que leia 5 números e apresente a soma e a média
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.println("Digite 5 Numero");
       double numeros = 0;
        double soma = 0;
        double contador;
        double media ;
        for (contador = 1 ; contador <= 5; contador++) {
            numeros = entrada.nextDouble();
            soma += numeros;
        }
        media = soma / contador;

        System.out.println(soma);
        System.out.println(media);
    }

}
