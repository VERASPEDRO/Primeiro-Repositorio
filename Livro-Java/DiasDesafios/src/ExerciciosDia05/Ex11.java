package ExerciciosDia05;

import java.util.Scanner;

public class Ex11 {
    public static void main(String[] args) {
        //        11. Crie um programa que leia dois números e apresente a divisão entre eles com quatro casas decimais.
        Scanner entrada  =new Scanner(System.in);
        System.out.print("Qual o primeriro numero ?");
        double numero01 = Double.parseDouble(entrada.nextLine());
        System.out.print("digite o segundo numero ? ");
        double numero02 = entrada.nextDouble();
        double divisao = (numero01 / numero02 );
        System.out.printf("a divisao entre os dois numeros e : %.4f%n  ", divisao);

        entrada.close();




    }


}
