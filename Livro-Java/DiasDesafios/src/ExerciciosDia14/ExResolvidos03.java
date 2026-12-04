package ExerciciosDia14;

import java.util.Scanner;

public class ExResolvidos03 {
    //3) Crie um programa que leia 5 números e apresente quantos são positivos, negativos e
    //zero.
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        int positivos = 0;
        int negativos = 0;
        int zeros = 0;

        for (int i = 0; i <= 5 ; i++ ){
            System.out.println("Digite o numero " + i + ":");
            int numero = Integer.parseInt(entrada.nextLine());

            if (numero >0 ){
                positivos ++;
            } else if (numero <0 ) {
                negativos ++;
            }else {
                zeros ++;
            }
        }
        System.out.println("Positivos: " + positivos);
        System.out.println("Negativos: " + negativos);
        System.out.println("Zeros: " + zeros);
        entrada.close();
    }
}
