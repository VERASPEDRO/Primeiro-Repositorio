package ExerciciosDia09;

import java.util.Scanner;

public class Ex06 {
    public static void main(String[] args) {
        //6. Crie um programa que leia um número de 1 a 7 e informe se o dia é útil ou fim de
        //semana, agrupando os casos
        Scanner entrada = new Scanner(System.in);

        System.out.println("Digite um numero de 1 a 7");
        int numero = entrada.nextInt();

    if (numero >= 1 && numero <= 5){
        System.out.println("Dias uteis");
    } else if (numero == 6 || numero == 7 ) {
        System.out.println("finais de semana");
    }else {
        System.out.println("Numero invalidos");
    }


    }
}