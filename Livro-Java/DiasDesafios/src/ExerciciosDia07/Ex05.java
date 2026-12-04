package ExerciciosDia07;

import java.util.Scanner;

public class Ex05 {
    public static void main(String[] args) {
        //5. Crie um programa que leia dois números e apresente true se os dois forem positivos.
        Scanner entrada  = new Scanner(System.in);

        System.out.println("Digite o primeiro numero: ");
        double numero01 = Double.parseDouble(entrada.nextLine());
        System.out.println("Digite o segundo numero: ");
        double numero02 = Double.parseDouble(entrada.nextLine());

        boolean resultado = numero01 >= 0 & numero02 >=0 ;
        System.out.println("o Resultado dos numeros e positivo : " + resultado);
        entrada.close();

    }
}
