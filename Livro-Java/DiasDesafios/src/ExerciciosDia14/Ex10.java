package ExerciciosDia14;

import java.util.Scanner;

public class Ex10 {
    //10.Crie um programa que leia 10 números e apresente apenas os pares.
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("Digite uma sequencia de 10 numeros ");

        int numeros = 0;

        for (int i = 1; i <=10; i++){
            numeros = entrada.nextInt();

            if (numeros % 2 == 0){
                System.out.println(numeros + " é par");
            }

        }

    }
}
