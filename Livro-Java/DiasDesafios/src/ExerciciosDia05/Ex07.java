package ExerciciosDia05;

import java.util.Scanner;
public class Ex07 {
    public static void main(String[] args) {
        //       7. Crie um programa que leia o peso e a altura de uma pessoa e apresente o IMC com duas casas decimais.

        Scanner entrada06 = new Scanner(System.in);
        System.out.println( "Qual eo seu peso ?");
        double peso = entrada06.nextDouble();
        System.out.println("Qual e a sual altura ? ");
        double altura = entrada06.nextDouble();
        double imc = peso  / Math.pow(altura , 2);
        System.out.printf("o IMC e : %.2f%n" + imc);

    }
}
