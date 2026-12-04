package ExerciciosDia14;

import java.util.Scanner;

public class EX12 {
    //12.Crie um programa que leia um número e informe se ele é primo.
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        int quantidadeDivisores = 0;

        int numero  = entrada.nextInt();

        for (int i = 1; i<= numero ; i++){

            if (numero % i == 0){

                quantidadeDivisores++;
            }
        }
        if (numero < 2) {
            System.out.println("Nao e primo");
        } else if (quantidadeDivisores == 2) {
            System.out.println("E primo");
        } else {
            System.out.println("Nao e primo");
        }
    }
}
