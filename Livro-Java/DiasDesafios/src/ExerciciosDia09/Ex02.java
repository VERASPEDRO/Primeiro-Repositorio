package ExerciciosDia09;

import java.util.Scanner;

public class Ex02 {
    public static void main(String[] args) {
        //02 Crie um programa que leia um mês e apresente quantos dias ele tem.
        Scanner entrada = new Scanner(System.in);

        System.out.print("Informe o Numero do mês (1  a 12):");
        int mes = Integer.parseInt(entrada.nextLine());

        switch (mes){
            case 2 -> System.out.println("28 dias");
            case 4, 6, 9, 11 -> System.out.println("30 dias");
            case 1 , 3, 5, 7,8,10,12 -> System.out.println("31 dias");
            default -> System.out.println("Numero Invalido");
        }


    }
}
