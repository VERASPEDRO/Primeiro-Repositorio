package ExerciciosDia09;

import java.util.Scanner;

public class Ex08 {
    public static void main(String[] args) {
        //8. Crie um programa que leia o código de um produto e apresente o nome dele, usando o
        //switch como expressão.

        Scanner entrada = new Scanner(System.in);

        System.out.print("Informe o cod de um produto: ");
        int codprod = Integer.parseInt(entrada.nextLine());

        switch (codprod){
            case 101375 -> System.out.println("Choco Leite");
            default -> System.out.println("COD INCORRETO ");
        }
        entrada.close();
    }
}
